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

import com.javaexpress.dto.CartItemRequestDTO;
import com.javaexpress.dto.CartItemResponseDTO;
import com.javaexpress.service.CartServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/cart")
public class CartItemController {

	@Autowired
	private CartServiceImpl cartServiceImpl;
	
	@PostMapping
	public CartItemResponseDTO addToCart(@Valid @RequestBody CartItemRequestDTO request) {
		return cartServiceImpl.addToCart(request);
	}
	
	@GetMapping("/{userId}")
	public List<CartItemResponseDTO> getCartByUser(@PathVariable Long userId) {
		return cartServiceImpl.getUserCart(userId);
	}
	
	@PutMapping
	public CartItemResponseDTO updateCartItem(@RequestBody CartItemRequestDTO request) {
		return cartServiceImpl.updateQuantity(request);
	}
	
	// TODO : student need to create only controller layer for deletemapping
}














