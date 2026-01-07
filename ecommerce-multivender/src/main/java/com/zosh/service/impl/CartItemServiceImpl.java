package com.zosh.service.impl;

import org.springframework.stereotype.Service;

import com.zosh.modal.CartItems;
import com.zosh.modal.User;
import com.zosh.repository.CartItemRepository;
import com.zosh.service.CartItemService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService{

	private final CartItemRepository cartItemRepository;
	
	@Override
	public CartItems updateCartItem(Long userId, Long id, CartItems cartItems) throws Exception {
		CartItems item = findCartItemById(id);
		
		User cartItemUser = item.getCart().getUser();
		
		if(cartItemUser.getId().equals(userId)) {
			item.setQuantity(cartItems.getQuantity());
			item.setMrpPrice(item.getMrpPrice()*item.getProduct().getMrpPrice());
			item.setSellingPrice(item.getQuantity()*item.getProduct().getSellingPrice());
			
			return cartItemRepository.save(item);
		}
		 throw new Exception("you can't update this cartItem");
	}

	@Override
	public void removeCartItem(Long userId, Long cartItemId) throws Exception {
		CartItems item = findCartItemById(cartItemId);
		
		User cartItemUser = item.getCart().getUser();
		
		if(cartItemUser.getId().equals(userId)) {
			cartItemRepository.delete(item);
		}
		else throw new Exception("you can't delete this item");
	}

	@Override
	public CartItems findCartItemById(Long id) throws Exception {
		
		return cartItemRepository.findById(id).orElseThrow(()-> new Exception("cart item not found with id - "+id));
	}

	
}
