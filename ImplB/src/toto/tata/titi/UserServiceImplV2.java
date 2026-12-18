package toto.tata.titi;

import java.util.List;

import org.mycompany.config.UserServiceConfig;
import org.mycompany.intf.UserService;
import org.mycompany.models.User;

@UserServiceConfig(mode = "prod")
public class UserServiceImplV2 implements UserService {
	@Override
	public List<User> getUsers() {	
		return List.of(new User("joe"), new User("jane"));
	}
}
