package com.zosh.service;

import com.zosh.modal.Cart;
import com.zosh.modal.CartItems;
import com.zosh.modal.Product;
import com.zosh.modal.User;

public interface CartService {

	public CartItems addCartItem(User user,Product product,String size, int quantity);
	
	public Cart findUserCart(User user);
}
