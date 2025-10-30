package com.javaexpress.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.javaexpress.dto.CartItemResponseDTO;

@Service
public class CartIntegrationService {

	public List<CartItemResponseDTO> getCart(Long userId) {
		// using feign client
		return null;
	}
}








