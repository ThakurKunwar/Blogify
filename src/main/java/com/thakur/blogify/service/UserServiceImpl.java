package com.thakur.blogify.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.thakur.blogify.model.Role;
import com.thakur.blogify.model.User;
import com.thakur.blogify.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository uRepo;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Override
	public void addUser(User u) {
		
		u.setPassword(passwordEncoder.encode(u.getPassword()));
		u.setConfirmPassword(null);
		u.setRole(Role.User);
		uRepo.save(u);
	}
	@Override
	public User Login(String un,String psw) {
		
		User user=uRepo.findByUsername(un);
		if(user!=null && passwordEncoder.matches(psw, user.getPassword()))
		{
			return user;
		}
		return null;
	}
	@Override
	public User userCheck(String un) {
		return uRepo.findByUsername(un);
		
	}
	@Override
	public void deleteUser(Long userId) {
	 uRepo.deleteById(userId);
		
	}
	@Override
	public void updateUser(User u) {
		uRepo.save(u);
		
	}
	
	

}
