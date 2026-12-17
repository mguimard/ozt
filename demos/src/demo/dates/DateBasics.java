package demo.dates;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.chrono.MinguoDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAmount;
import java.util.Date;
import java.util.Locale;

public class DateBasics {
	
	static ZoneId paris = ZoneId.of("Europe/Paris"); // +1 UTC
	static ZoneId tokyo = ZoneId.of("Asia/Tokyo"); // +9 UTC
	static ZoneId CET = ZoneId.of("CET");
	
	public static void main(String[] args) {
		Locale.setDefault(Locale.FRENCH);
		System.out.println(LocalDate.now());
		
	}
	
	public static void main17(String[] args) {
		System.out.println(DayOfWeek.MONDAY.getValue());
		System.out.println(DayOfWeek.SUNDAY.getValue());
		
		System.out.println(Month.JANUARY.getValue());
	}
	
	public static void main16(String[] args) {
		
		MinguoDate md = MinguoDate.now();
		System.out.println(md);
		
		LocalDate d = LocalDate.now();
		System.out.println(d);
		
		boolean equals = d.equals(md);
		boolean isEqual = d.isEqual(md);
		
		System.out.println(equals);
		System.out.println(isEqual);
		
		System.out.println(d.isAfter(md));
		
	}
	
	public static void main15(String[] args) {
		
		LocalTime lt = LocalTime.parse("09:00:00");
		System.out.println(lt);
		
		LocalDate d = LocalDate.parse("2026-12-17");
		System.out.println(d);
		
		LocalDateTime ldt = LocalDateTime.parse("2026-12-17T09:00:00.000000001");
		System.out.println(ldt);
		
		ZonedDateTime zdt = ZonedDateTime.parse("2026-12-17T09:00:00Z");
		System.out.println(zdt.withZoneSameInstant(paris));
		
	}
	
	public static void main14(String[] args) {
		
		Instant i = Instant.now();
		
		ZonedDateTime tok = ZonedDateTime.ofInstant(i, tokyo);
		ZonedDateTime par = ZonedDateTime.ofInstant(i, paris);
		
		System.out.println(tok);
		System.out.println(par);
		
		Duration d = Duration.between(par, tok);
		System.out.println(d);
		
		// boom
		//Duration d2 = Duration.between(par.toLocalDate(), tok.toLocalDate());
		//System.out.println(d2);
		
		Duration d3 = Duration.between(par.toLocalDateTime(), tok.toLocalDateTime());
		System.out.println(d3);
		
		Period p = Period.between(par.toLocalDate(), tok.toLocalDate());
		System.out.println(p);		
	}
	
	public static void main13(String[] args) {
		ZoneOffset plus1 = ZoneOffset.ofHours(1);
		
		ZonedDateTime nowUTC = ZonedDateTime.of(LocalDateTime.now(), ZoneId.of("UTC"));
		System.out.println(nowUTC);
		
		Instant i = nowUTC.toInstant();
		ZonedDateTime p = ZonedDateTime.ofInstant(i, plus1);
		System.out.println(p);
		System.out.println(p.toLocalDateTime());
	}
	
	public static void main12(String[] args) {
		System.out.println(ZoneId.getAvailableZoneIds());
	}
	
	public static void main11(String[] args) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy mm MMM");
		
		LocalDateTime ldt = LocalDateTime.now();
		
		String s = dtf.format(ldt);
		System.out.println(s);
	}
	
	public static void main10(String[] args) {
		ZonedDateTime noonAtTokyo = ZonedDateTime.of(LocalDateTime.of(LocalDate.now(), LocalTime.of(12, 0)), tokyo);
		System.out.println(noonAtTokyo);
		
		ZonedDateTime p = noonAtTokyo.withZoneSameInstant(paris);
		System.out.println(p);
		
		ZonedDateTime p2 = noonAtTokyo.withZoneSameLocal(paris);
		System.out.println(p2);
	}	
	
	public static void main9(String[] args) {
		// En France métropolitaine, le passage à l'heure d'été 2027 
		// aura lieu le dimanche 28 mars 2027 (dans la nuit du samedi 27 au dimanche 28)
		// : à 2 h du matin, il sera 3 h (UTC+2), soit une heure de sommeil en moins.
				
		LocalDateTime d = LocalDateTime.of(2027,03,28, 01, 59, 00);
		System.out.println(d);
		
		LocalDateTime d1 = d.plus(Duration.ofMinutes(1));
		System.out.println(d1); // 02:00	
		
		ZonedDateTime zdt = ZonedDateTime.of(d, paris);
		System.out.println(zdt);
		
		ZonedDateTime zdt1 = zdt.plusMinutes(1);
		System.out.println(zdt1);
	}
	
	public static void main8(String[] args) {
		// old to new API
		Date d = new Date();
		System.out.println(d);
		Instant i = d.toInstant();		
		
		LocalDateTime ldt = i.atZone(paris).toLocalDateTime();
		System.out.println(ldt);
	}
	
	public static void main7(String[] args) {
		// Epoch: 1970-01-01
		LocalDate ld = LocalDate.ofEpochDay(-1);
		System.out.println(ld);
		
		System.out.println(LocalDate.MIN);
		System.out.println(LocalDate.MAX);
		
		System.out.println(LocalTime.MIN);
		System.out.println(LocalTime.MAX); // nanos
	}
	
	public static void main6(String[] args) {
		LocalDate d = LocalDate.of(2025, 02, 29); // leap year ??
		System.out.println(d);
	}
	
	public static void main5(String[] args) {
		LocalDateTime ldt = LocalDateTime.now();
		LocalTime lt = LocalTime.of(9, 0);
		
		Duration diff = Duration.between(lt, ldt);
		System.out.println(diff);
	}
	
	public static void main4(String[] args) {
		LocalTime t = LocalTime.now();
		Duration plus10Minutes = Duration.ofMinutes(10);
		System.out.println(t.plus(plus10Minutes));
		
		System.out.println(t.plus(Period.ofDays(2))); // boom		
		System.out.println(Duration.between(LocalDate.now(), LocalTime.now())); // boom
	}
	
	public static void main3(String[] args) {
		LocalDate d = LocalDate.now();
		Period twoDays = Period.ofDays(-2);
		
		LocalDate nowPlusTwoDays = d.minus(twoDays);
		
		System.out.println(d); // immutable
		System.out.println(nowPlusTwoDays); // 	
	}
	
	public static void main2(String[] args) {
		Temporal d = LocalDate.of(2026, 12,17);
		System.out.println(d);
		
		Temporal t = LocalTime.now();
		System.out.println(t);
		
		TemporalAmount p = Period.of(1, 2, 3);
		System.out.println(p);
		
		TemporalAmount du = Duration.ofMinutes(3);
		System.out.println(du);
		
		// ---
		
		LocalDateTime ldt = LocalDateTime.of((LocalDate)d, (LocalTime)t);
		System.out.println(ldt);		
	}
	
}
 