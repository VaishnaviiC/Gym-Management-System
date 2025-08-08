package com.paymentservice.feign;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.paymentservice.DTO.UserDto;

@FeignClient(name = "USER-SERVICE")
public interface UserFeignClient {
	@GetMapping("/admin/user/{id}")
    public UserDto getByUserId(@PathVariable("id") Long userId);
}
