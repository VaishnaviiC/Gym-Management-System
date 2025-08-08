package com.Service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.Entity.Role;
import com.Entity.User;
import com.Exception.UserException;
import com.Repository.AdminRepo;

@Service
public class AdminService {

	@Autowired
	AdminRepo adminrepo;

	public List<User> getAllTrainers() {
		return adminrepo.findByRole(Role.TRAINER);
	}
	
	
	
//	public  Page<User> getAllUsers(Pageable pageable)
//	{
//		return adminrepo.findAll(pageable);
//	}
//	public Page<User> getAllUsers(Pageable pageable) {
//	    return adminrepo.findByRole(Role.MEMBER, pageable);
//	}

	public Page<User> getAllUsers(List<Role> roles, Pageable pageable) {
	    List<Role> role = Arrays.asList(Role.MEMBER, Role.TRAINER);
	    return adminrepo.findByRoleIn(role, pageable);
	}

//	public User deletebyId(Long userId) throws UserException{
//		// TODO Auto-generated method stub
//		Optional<User> u=adminrepo.findById(userId);
//		
//		if(u.isPresent())
//		{
//			adminrepo.deleteById(userId);
//		}
//		else
//		{
//			throw new UserException("UserId is not Found");
//		}
//		return u.get();
//	}
	
	public User deletebyId(Long userId) throws UserException {
	    User user = adminrepo.findById(userId)
	        .orElseThrow(() -> new UserException("UserId not found"));

	    adminrepo.deleteById(userId);
	    return user;
	}



	
}
