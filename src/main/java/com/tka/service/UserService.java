package com.tka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.Repository.UserRepository;
import com.tka.entity.User;

@Service
public class UserService {
	@Autowired
	private UserRepository repository;
	
	public User loginUser(String username,String password) {
		User user=repository.findByUsernameAndPassword(username, password);
		return user;
	}
}
