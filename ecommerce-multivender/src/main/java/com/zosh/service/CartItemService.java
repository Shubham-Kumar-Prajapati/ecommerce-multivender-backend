package com.zosh.service;

import com.zosh.modal.CartItems;

public interface CartItemService {

	CartItems updateCartItem(Long userId,Long id,CartItems cartItems) throws Exception;
	void removeCartItem(Long userId, Long cartItemId) throws Exception;
	CartItems findCartItemById(Long id) throws Exception;
	
}
