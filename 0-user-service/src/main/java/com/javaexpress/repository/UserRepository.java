package com.javaexpress.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaexpress.models.User;

public interface UserRepository extends JpaRepository<User, Long>{

	// DSL
	
	// select * from user where emailId=?
	Optional<User> findByEmail(String emailId);
	
	Optional<User> findByEmailOrPhone(String emailId,String phone);
	
	Optional<User> findByCredentialUsername(String username);
}
