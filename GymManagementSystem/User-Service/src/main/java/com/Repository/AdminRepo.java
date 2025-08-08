package com.Repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.Entity.Role;
import com.Entity.User;

public interface AdminRepo extends JpaRepository<User, Long>{
	List<User> findByRole(Role role);
	
	Page<User> findByRoleIn(List<Role> roles, Pageable pageable);
//	Page<User> findByRole(Role role, Pageable pageable);



}
