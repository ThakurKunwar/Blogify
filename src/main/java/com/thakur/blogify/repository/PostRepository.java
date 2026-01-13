package com.thakur.blogify.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.thakur.blogify.model.Post;
import com.thakur.blogify.model.User;

public interface PostRepository extends JpaRepository<Post,Long> {

	//see all post in order
	List<Post> findAllByOrderByCreatedAtDesc();
   
	//to see my or anyuser posts
	List<Post> findByAuthorOrderByCreatedAtDesc(User author);
	
	//for searching by title
	List<Post> findByTitleContainingIgnoreCase(String title);
	
	//for search by user
	List<Post> findByAuthor_UsernameContainingIgnoreCase(String username);

}
