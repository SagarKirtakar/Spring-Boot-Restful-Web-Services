package in.sk.main.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.sk.main.entities.User;
import in.sk.main.services.UserService;

@RestController
public class MyController {

	@Autowired
	private UserService userService;
	
	@PostMapping("/user")
	public User addUserDetails(@RequestBody User user) {
		return userService.createUser(user);
	}
	
	@GetMapping("/user")
	public List<User> getAllUser() {
		return userService.getAllUser();
	}
	
	@GetMapping("/user/{id}")
	public ResponseEntity<User> getUserDetails(@PathVariable int id) {
		User user = userService.getUserDetails(id).orElse(null);
		if(user != null) {
			return ResponseEntity.ok().body(user);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PutMapping("/user/{id}")
	public ResponseEntity<User> updateUser(@RequestBody User  user, @PathVariable int id) {
		User updateUser = userService.updateUserById(user, id);
		if(updateUser != null) {
			return ResponseEntity.ok().body(updateUser);
		}else {
			return ResponseEntity.notFound().build();
		}
		
	}
	
	
		@DeleteMapping("/user/{id}")
		public ResponseEntity<Void> updateUser(@PathVariable int id) {
			 userService.deleteUserById(id);
			 return ResponseEntity.noContent().build();
	}
}
