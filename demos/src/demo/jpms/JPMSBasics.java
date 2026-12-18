package demo.jpms;

import java.util.ServiceLoader;

import org.mycompany.config.UserServiceConfig;
import org.mycompany.intf.UserService;

public class JPMSBasics {

	public static void main(String[] args) {
		ServiceLoader<UserService> loader = ServiceLoader.load(UserService.class);
		
		loader.
			forEach(impl -> {
				Class<?> c = impl.getClass();
				
				for(var a : c.getAnnotations()) {
					if(a instanceof UserServiceConfig config) {
						String mode = config.mode();
						System.out.println(mode);
						System.out.println(impl.getUsers());
					}
				}
			});
		
		/*
		UserService impl = loader.findFirst().orElseThrow(RuntimeException::new);
		System.out.println(impl.getUsers());
		*/
	}
	
}
