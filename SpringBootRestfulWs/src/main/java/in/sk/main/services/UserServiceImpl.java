package in.sk.main.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sk.main.entities.User;
import in.sk.main.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public User createUser(User user) {
		
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUser() {
		
		return userRepository.findAll();
	}

	@Override
	public Optional<User> getUserDetails(int id) {
		
		return userRepository.findById(id);
	}

	@Override
	public User updateUserById(User user, int id) {
		User userData = userRepository.findById(id).orElse(null);
		
		if(userData != null) {
			return userRepository.save(user);
		}else {
			throw new RuntimeException("User not found with this id: "+id);
		}
	}

	@Override
	public void deleteUserById(int id) {
		userRepository.deleteById(id);
		
	}

}
