package com.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;
import org.springframework.stereotype.Repository;

import com.Entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
	public User findByEmail(String username);

	public User findByUserId(Long userId);
	
	

}
