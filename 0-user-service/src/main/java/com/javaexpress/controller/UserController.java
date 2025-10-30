package com.javaexpress.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.dto.UserDto;
import com.javaexpress.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;
	
	@PostMapping
	public UserDto createUser(@Valid @RequestBody UserDto userDto) {
		return userService.save(userDto);
	}
	
	@GetMapping("/{userId}")
	public UserDto fetchUser(@PathVariable Long userId) {
		return userService.findBy(userId);
	}
	
	@GetMapping("/username/{username}")
	public UserDto getUserByUsername(@PathVariable String username) {
		return userService.findByUsername(username);
	}
	
	@GetMapping
	public List<UserDto> getAllUsers() {
		return userService.findAll();
	}
	
	@PutMapping("/{userId}")
	public UserDto updateUser(@PathVariable Long userId,@RequestBody UserDto input) {
		return userService.update(userId, input);
	}
	
}
