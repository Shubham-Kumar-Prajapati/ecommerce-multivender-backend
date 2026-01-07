package com.zosh.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zosh.config.JwtProvider;
import com.zosh.modal.User;
import com.zosh.repository.UserRepository;
import com.zosh.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private JwtProvider jwtProvider ;
	
	@Override
	public User findUserByJwtToken(String jwt) throws Exception {
		System.out.println("service impl   =====> "+jwt);
		System.out.println(jwtProvider);
		String email = jwtProvider.getEmailFromJwtToken(jwt);
		User user = this.findUserByEmail(email);
		return user;
	}

	@Override
	public User findUserByEmail(String email) throws Exception {
		User user = userRepository.findByEmail(email);
		if(user==null) {
			throw new Exception("user not found with email - "+email);
		}
		return user;
	}

}
