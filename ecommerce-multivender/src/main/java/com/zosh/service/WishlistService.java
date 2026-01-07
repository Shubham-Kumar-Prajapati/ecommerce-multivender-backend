package com.zosh.service;

import com.stripe.model.Product;
import com.zosh.modal.User;
import com.zosh.modal.Wishlist;

public interface WishlistService {

	Wishlist createWishlist(User user);
	Wishlist getWishlistByUserId(User user);
	Wishlist addProductToWishList(User user,Product product);
	Wishlist addProductToWishList(User user, com.zosh.modal.Product product);
}
