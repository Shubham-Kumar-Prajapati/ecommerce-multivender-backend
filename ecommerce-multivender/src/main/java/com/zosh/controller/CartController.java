package com.zosh.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zosh.modal.Cart;
import com.zosh.modal.CartItems;
import com.zosh.modal.Product;
import com.zosh.modal.User;
import com.zosh.request.AddItemRequest;
import com.zosh.response.ApiResponse;
import com.zosh.service.CartItemService;
import com.zosh.service.CartService;
import com.zosh.service.ProductService;
import com.zosh.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {

	private final CartService cartService;
	private final CartItemService cartItemService;
	private final UserService userService;
	private final ProductService productService;
	
	@GetMapping
	public ResponseEntity<Cart> findUserCartHandler(@RequestHeader("Authorization") String jwt) throws Exception{
		User user = userService.findUserByJwtToken(jwt);
		Cart cart = cartService.findUserCart(user);
		
		return new ResponseEntity<>(cart,HttpStatus.OK);
	}
	
	@PutMapping("/add")
	public ResponseEntity<CartItems> addItemToCart(@RequestBody AddItemRequest req,@RequestHeader("Authorization") String jwt) throws Exception{
		
		User user = userService.findUserByJwtToken(jwt);
		
		Product product = productService.findProductById(req.getProductId());
		
		CartItems item = cartService.addCartItem(user, product, req.getSize(), req.getQuantity());
		
		ApiResponse res = new ApiResponse();
		res.setMessage("item added to cart successfully");
		
		return new ResponseEntity<>(item, HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/item/{cartItemId}")
	public ResponseEntity<ApiResponse> deleteCartItemHandler(@PathVariable Long cartItemId,@RequestHeader("Authorization") String jwt) throws Exception{
		
		User user = userService.findUserByJwtToken(jwt);
		
		cartItemService.removeCartItem(user.getId(), cartItemId);
		
		ApiResponse res = new ApiResponse();
		res.setMessage("item remove from cart");
		
		return new ResponseEntity<>(res,HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/item/{cartItemId}")
	public ResponseEntity<CartItems> updateCartItemHandler(@PathVariable Long cartItemId,@RequestBody CartItems cartItems,@RequestHeader("Authorization") String jwt ) throws Exception{
		
		User user = userService.findUserByJwtToken(jwt);
		
		CartItems updateCartItem = null;
		
		if(cartItems.getQuantity() >0) {
			updateCartItem = cartItemService.updateCartItem(user.getId(), cartItemId, cartItems);
		}
		return new ResponseEntity<>(updateCartItem, HttpStatus.ACCEPTED);
	}
}
