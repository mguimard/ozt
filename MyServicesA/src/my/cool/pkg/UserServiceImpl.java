package my.cool.pkg;

import java.util.List;

import org.mycompany.config.UserServiceConfig;
import org.mycompany.intf.UserService;
import org.mycompany.models.User;

@UserServiceConfig(mode = "dev")
public class UserServiceImpl implements UserService {
	@Override
	public List<User> getUsers() {
		return List.of(new User("alice"), new User("bob"));		
	}
}
