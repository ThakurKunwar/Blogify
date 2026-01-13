package com.thakur.blogify.service;

import java.util.List;

import com.thakur.blogify.model.Post;
import com.thakur.blogify.model.User;

public interface PostService {
	
	void addPost(Post post,User author);
	List<Post> searchByTitle(String title);
	void deletePost(Long postId,User author);
	List<Post> getAllPost();
	List<Post> getAuthorPost(User author);
	List<Post> searchByAuthor(String username);
	Post getPostById(Long postId);

}
