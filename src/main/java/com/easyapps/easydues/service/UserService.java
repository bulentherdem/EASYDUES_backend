package com.easyapps.easydues.service;


import java.util.Optional;

import com.easyapps.easydues.model.User;


public interface UserService {

	User saveUser(User newUser);
	
	boolean activateUserByToken(String token); 

	Optional<User>  findByEmail(String username);

	
}
