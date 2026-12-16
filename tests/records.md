## **Question 1 – Purpose of Records**

What is the main purpose of a record in Java?

```
public record Person(String name, int age) {}
```

A. To create a mutable class.

B. To create a concise data carrier.

C. To replace interfaces.

D. To create a singleton.

## **Question 2 – Accessors**

What is the correct way to access a record component?

```
public record Person(String name, int age) {}

Person p = new Person("Alice", 25);
```

A. `p.name()`

B. `p.getName()`

C. `p.name`

D. `p.getName`

## **Question 3 – Immutability**

What happens when you try to modify a record component?

```
public record Person(String name) {}

Person p = new Person("Alice");
p.name = "Bob";
```

A. The name is changed.

B. A new record is created.

C. Compilation error.

D. Runtime exception.

## **Question 4 – Canonical Constructor**

Which constructor is automatically generated?

```
public record Point(int x, int y) {}
```

A. A no-argument constructor.

B. A canonical constructor with `x` and `y`.

C. A private constructor.

D. A constructor with default values.


## **Question 5 – Additional Fields**

Can a record declare additional instance fields?

```
public record Person(String name) {
    private int age;
}
```

A. Yes, always.

B. Yes, if they are static.

C. No, additional instance fields are forbidden.

D. Yes, if they are public.

## **Question 6 – toString()**

What is the output of this code?

```
public record User(String name) {}

User u = new User("John");
System.out.println(u);
```

A. `John`

B. `User[name=John]`

C. `User@` followed by a hash.

D. Compilation error.
