package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Role;
import com.Entity.User;
import com.Exception.UserException;
import com.Service.AdminService;

@RestController
@RequestMapping("/admin")
//@CrossOrigin("/")
@CrossOrigin("http://localhost:4200")
public class AdminController {

	@Autowired
	AdminService adminservice;

	@GetMapping("/trainer/all")
	public ResponseEntity<List<User>> getAllTrainers() {

		List<User> trainers = adminservice.getAllTrainers();
		return ResponseEntity.ok(trainers);
	}
	
//	
//	@GetMapping("/users/all")
//	public ResponseEntity<Page<User>> getAllUsers(@RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "5") int size,
//            @RequestParam(defaultValue = "userId") String sortBy,
//            @RequestParam(defaultValue = "true") boolean ascending) {
//		Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
//        Pageable pageable = PageRequest.of(page, size, sort);
//        return new ResponseEntity<>(adminservice.getAllUsers(pageable), HttpStatus.OK);
//    }
		
	@GetMapping("/users/all")
	public ResponseEntity<Page<User>> getUsersByRoles(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size,
	        @RequestParam(defaultValue = "userId") String sortBy,
	        @RequestParam(defaultValue = "true") boolean ascending,
	        @RequestParam List<Role> roles) {

	    Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
	    Pageable pageable = PageRequest.of(page, size, sort);
	    Page<User> users = adminservice.getAllUsers(roles, pageable);
	    return new ResponseEntity<>(users, HttpStatus.OK);
	}

	@DeleteMapping("/deleteuser/{userId}")
	public ResponseEntity<User> deleteUser(@PathVariable Long userId) throws UserException {
		User deletedUser = adminservice.deletebyId(userId);
		return ResponseEntity.ok(deletedUser);
	}

}
