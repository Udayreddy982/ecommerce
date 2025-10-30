package com.javaexpress.dto;

import com.javaexpress.models.RoleBasedAuthority;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CredentialDto {

	private String username;
	//private String password;
	private RoleBasedAuthority roleBasedAuthority;
}
