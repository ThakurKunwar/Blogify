package com.thakur.blogify.service;

import com.thakur.blogify.model.User;

public interface UserService {
	
	public void addUser(User u);
	public User Login(String un,String psw);
	public User userCheck(String un);
	public void deleteUser(Long UserId);
	public void updateUser(User u);
	

}
