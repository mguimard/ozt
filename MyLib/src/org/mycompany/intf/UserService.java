package org.mycompany.intf;

import java.util.List;

import org.mycompany.models.User;

public interface UserService {
	public abstract List<User> getUsers();	
}
