package com.javaexpress.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class OrderResponseDTo {

	private Long orderId;
	private Long userId;
	private BigDecimal totalPrice;
	private String status;
	private LocalDateTime placedAt;
	private List<OrderItemResponseDTO> items;
	private UserDto user;
}
