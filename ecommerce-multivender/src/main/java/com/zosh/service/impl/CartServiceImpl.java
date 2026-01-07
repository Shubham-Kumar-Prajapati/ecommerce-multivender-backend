package com.zosh.service.impl;

import org.springframework.stereotype.Service;

import com.zosh.modal.Cart;
import com.zosh.modal.CartItems;
import com.zosh.modal.Product;
import com.zosh.modal.User;
import com.zosh.repository.CartItemRepository;
import com.zosh.repository.CartRepository;
import com.zosh.service.CartService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService{

	public final CartRepository cartRepository;
	public final CartItemRepository cartItemRepository;
	
	
	@Override
	public CartItems addCartItem(User user, Product product, String size, int quantity) {
		Cart cart = findUserCart(user);
		
		CartItems isPresent = cartItemRepository.findByCartAndProductAndSize(cart, product, size);
		
		if(isPresent == null) {
			CartItems cartItems = new CartItems();
			cartItems.setProduct(product);
			cartItems.setQuantity(quantity);
			cartItems.setUserId(cart.getId());
			cartItems.setSize(size);
			
			int totalPrice = quantity * product.getSellingPrice();
			cartItems.setSellingPrice(totalPrice);
			cartItems.setMrpPrice(quantity*product.getMrpPrice());
			
			cart.getCartItems().add(cartItems);
			cartItems.setCart(cart);
			
			return cartItemRepository.save(cartItems );
			
		}
		return isPresent;
	}

	@Override
	public Cart findUserCart(User user) {
		Cart cart = cartRepository.findByUserId(user.getId());
		
		int totalPrice = 0;
		int totalDiscountedPrice = 0;
		int totalItem = 0;
		
		for(CartItems cartItem:cart.getCartItems()) {
			totalPrice += cartItem.getMrpPrice();
			totalDiscountedPrice += cartItem.getSellingPrice();
			totalItem += cartItem.getQuantity();
		}
		
		cart.setTotalMrpPrice(totalPrice);
		cart.setTotalItems(totalItem);
		cart.setTotalSellingPrice(calculateDiscountPercentage(totalPrice, totalDiscountedPrice));
		cart.setDiscount(totalDiscountedPrice);
		cart.setTotalItems(totalItem);
		
		return cart;
	}
	
	private int calculateDiscountPercentage(int mrpPrice, int sellingPrice) {

		if(mrpPrice<= 0) {
			return 0;
		}
		
		double discount = mrpPrice-sellingPrice;
		double discountPercentage = (discount/mrpPrice)*100;
		return (int) discountPercentage;
	}


}
