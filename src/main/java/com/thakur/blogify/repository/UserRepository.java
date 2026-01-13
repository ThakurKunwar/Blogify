package com.thakur.blogify.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.thakur.blogify.model.User;

public interface UserRepository extends JpaRepository<User,Long> {

	User findByUsernameAndPassword(String un,String psw);
	User findByUsername(String un);
}
