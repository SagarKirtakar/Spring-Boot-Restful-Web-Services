package in.sk.main.services;

import java.util.List;
import java.util.Optional;

import in.sk.main.entities.User;

public interface UserService {

	public User createUser(User user);
	
	public List<User> getAllUser();
	
	public Optional<User> getUserDetails(int id);
	
	public User updateUserById(User user, int id);
	
	public void deleteUserById(int id);
}
