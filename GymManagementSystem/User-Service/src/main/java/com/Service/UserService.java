package com.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.Dtos.RegisterDto;
import com.Entity.Role;
import com.Entity.User;
import com.Entity.UserPrincipal;
import com.Exception.UserException;
import com.Repository.UserRepo;

@Service
public class UserService implements UserDetailsService {

	@Autowired
	private UserRepo repo;

	@Autowired
	Email emailService;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		System.out.println(repo.findByEmail(username).getUsername());
		if (!repo.findByEmail(username).getUsername().isEmpty()) {
			return new UserPrincipal(repo.findByEmail(username));
		} else {
			throw new UsernameNotFoundException("User Not Found");
		}
	}

	public User findUser(String username) {
		// TODO Auto-generated method stub
		return repo.findByEmail(username);
	}

	public User registerUser(RegisterDto register) throws UserException {
		try {

			if (!register.getPassword().equals(register.getConfirmPassword())) {
				throw new UserException("Passwords do not match");
			}
			
			User user = new User();
			user.setUsername(register.getUsername());
			user.setEmail(register.getEmail());
			BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
			user.setPassword(encoder.encode(register.getPassword()));
			user.setRole(register.getRole());
			user.setAge(register.getAge());
			user.setGender(register.getGender());
			user.setPhoneNumber(register.getPhoneNumber());
//			user.setEmail(email);
			User userObj = repo.save(user);

			String to = user.getEmail();
			String subject = "Welcome to FitLife Gym!";
			String body = "Dear " + user.getUsername() + ",\n\n"
					+ "Welcome to FitLife Gym! Your account has been successfully created.\n\n"
					+ "You can now explore workout plans, book sessions with trainers, and manage your membership online.\n\n"
					+ "Stay strong and committed — your fitness journey starts now!\n\n" + "Best regards,\n"
					+ "FitLife Gym Team";

			emailService.email("noreply@gym.fitlife.com", to, subject, body);

			return userObj;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			throw new UserException("Failed to register Employee");
		}

	}

	public User getUserById(Long userId) {
	    return repo.findByUserId(userId);
	        
	}



}
