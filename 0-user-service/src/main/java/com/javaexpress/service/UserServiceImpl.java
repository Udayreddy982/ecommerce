package com.javaexpress.service;

import java.util.List;
import java.util.Optional;import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.CredentialDto;
import com.javaexpress.dto.UserDto;
import com.javaexpress.exception.UserNotFoundException;
import com.javaexpress.models.Credential;
import com.javaexpress.models.User;
import com.javaexpress.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public UserDto save(UserDto userDto) {
		// TODO Auto-generated method stub
		CredentialDto credentialDto = userDto.getCredential();
		User user = new User();
		BeanUtils.copyProperties(userDto, user);
		
		Credential credential = new Credential();
		BeanUtils.copyProperties(credentialDto, credential);
		
		// set bidirectional relationship
		credential.setUser(user);
		user.setCredential(credential);
		
		User dbUser = userRepository.save(user);
		Credential dbCredential = dbUser.getCredential();
		
		UserDto userResponse = mapToDto(dbUser, dbCredential);
		
		return userResponse;
	}

	private UserDto mapToDto(User dbUser, Credential dbCredential) {
		UserDto userResponse = new UserDto();
		BeanUtils.copyProperties(dbUser, userResponse);
		
		CredentialDto credentailResponse = new CredentialDto();
		BeanUtils.copyProperties(dbCredential, credentailResponse);
		
		userResponse.setCredential(credentailResponse);
		return userResponse;
	}

	@Override
	public UserDto findBy(Long userId) {
		// TODO Auto-generated method stub
		 Optional<User> optional = userRepository.findById(userId);
		 if(optional.isPresent()) {
			 User dbUser = optional.get();
			 Credential dbCrdential = dbUser.getCredential();
			 return mapToDto(dbUser, dbCrdential);
		 } else {
			 throw new UserNotFoundException("User Not Exists in DB");
		 }
	}

	@Override
	public List<UserDto> findAll() {
		return userRepository.findAll()
				.stream()
				.map(user -> mapToDto(user, user.getCredential()))
				.collect(Collectors.toList());
				
	}

	@Override
	public UserDto update(Long userId, UserDto userDto) {
		
		User dbUser = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User id not exits in db"));
		
		dbUser.setFirstName(userDto.getFirstName());
		dbUser.setLastName(userDto.getLastName());
		dbUser.setEmail(userDto.getEmail());
		dbUser.setPhone(userDto.getPhone());
		
		userRepository.save(dbUser);
		
		return mapToDto(dbUser, dbUser.getCredential());
	}

	@Override
	public UserDto findByUsername(String username) {
		return userRepository.findByCredentialUsername(username)
				.map(user -> mapToDto(user, user.getCredential()))
				.orElseThrow(() -> new UserNotFoundException("Username not found in db"));
				
	}

	
}
