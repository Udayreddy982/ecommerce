package com.javaexpress.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.javaexpress.model.CartItem;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

	CartItem findByUserIdAndProductId(Long userId,Long proudctId);
	
	List<CartItem> findByUserId(Long userId);
	
	void deleteByUserIdAndProductId(Long userId,Long productId);
}
