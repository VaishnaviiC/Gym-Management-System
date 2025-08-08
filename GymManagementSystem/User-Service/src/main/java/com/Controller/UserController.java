package com.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Dtos.RegisterDto;
import com.Dtos.UserDto;
import com.Entity.User;
import com.Exception.UserException;
import com.Service.UserService;
import com.jwt.JwtService;

import lombok.extern.slf4j.Slf4j;

@RestController()
@CrossOrigin("http://localhost:4200")
@Slf4j
public class UserController {

	@Autowired
	UserService userservice;
	
	@Autowired
	AuthenticationManager authManager;

	@Autowired
	JwtService jwt;
	
	@Autowired
	Environment environment;

	@PostMapping("/user/login")
	public ResponseEntity<Map<String, String>> loginUser(@RequestBody UserDto user) throws UserException {
		System.out.println(user);
		log.info("User trying to login");

		try {
			Authentication auth = authManager
					.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));

			if (auth.isAuthenticated()) {
				System.out.println("token");
				log.info("User is authenticated");

				User u = userservice.findUser(user.getEmail());
				String userInformation = u.getEmail() + ":" + u.getRole().name();
				String token = jwt.tokenGenerator(userInformation);

				Map<String, String> map = new HashMap<>();
				map.put("userId", String.valueOf(u.getUserId()));
				map.put("token", token);
				map.put("Role", u.getRole().name());

				return new ResponseEntity<>(map, HttpStatus.OK);
			} else {

				throw new UserException("Authentication failed");
			}

		} catch (AuthenticationException e) {
			log.warn("Authentication failed: {}", e.getMessage());
			throw new UserException("Email or Password is invalid");
		}
	}

	@PostMapping("/user/register")
	public ResponseEntity<User> registerUser(@RequestBody RegisterDto registerDto) throws UserException {
		User registeredUser = userservice.registerUser(registerDto);

		return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
	}

	@GetMapping("/admin/user/{id}")
	public ResponseEntity<User> getByUserId(@PathVariable("id") Long userId) {
		System.out.println(environment.getProperty("local.server.port"));
		User user = userservice.getUserById(userId);
		return ResponseEntity.ok(user);

	}

}
