package com.Dtos;

import com.Entity.Role;

import lombok.Data;

@Data
public class RegisterDto {
	private String username;
	private String email;
	private String password;
	private String confirmPassword;
	private String gender;
	private int age;
	private String phoneNumber;
	private Role role;
	

}
