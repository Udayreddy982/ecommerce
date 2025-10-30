package com.javaexpress.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.CartItemResponseDTO;
import com.javaexpress.dto.PlaceOrderRequestDto;
import com.javaexpress.exception.ResourceNotFoundException;
import com.javaexpress.model.OrderItem;
import com.javaexpress.repository.OrderRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private CartIntegrationService cartIntegrationService;
	
	public void placeOrder(PlaceOrderRequestDto request) {
		
		List<CartItemResponseDTO> cartItems = cartIntegrationService.getCart(request.getUserId());
		if(cartItems.isEmpty()) {
			throw new ResourceNotFoundException("CarItems are empty");
		}
		BigDecimal totalPrice = calculateTotalPrice(cartItems);
		
		buildOrderItems(cartItems);
		
		//createOrder(request.getUserId(),totalPrice,);
		
	}

	private List<OrderItem> buildOrderItems(List<CartItemResponseDTO> cartItems) {
		
		return null;
	}

	private BigDecimal calculateTotalPrice(List<CartItemResponseDTO> cartItems) {
		BigDecimal total = BigDecimal.ZERO;
		for(CartItemResponseDTO item : cartItems) {
			BigDecimal productPrice = item.getProduct().getPrice();
//			Integer availableInventory = item.getProduct().getStock(); // 2
//			if(availableInventory >= item.getQuantity()) {
//				
//			}
			total = total.add(productPrice.multiply(BigDecimal.valueOf(item.getQuantity())));
		}
		return total;
	}
	
	
	
	
	
}
