package com.example.demo.FeignClientLayer;




import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


import com.example.demo.Entitys.UserDto;

@FeignClient(name = "User-Service")
public interface UserClient {
	@GetMapping("/admin/user/{id}")
    public UserDto getByUserId(@PathVariable("id") Long userId);
}

