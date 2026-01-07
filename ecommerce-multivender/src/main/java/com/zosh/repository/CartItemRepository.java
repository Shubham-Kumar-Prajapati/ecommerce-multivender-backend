package com.zosh.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zosh.modal.Cart;
import com.zosh.modal.CartItems;
import com.zosh.modal.Product;

public interface CartItemRepository extends JpaRepository<CartItems, Long>{

	CartItems findByCartAndProductAndSize(Cart cart,Product product,String size);
}
