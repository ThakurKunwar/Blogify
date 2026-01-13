package com.thakur.blogify.service;

import java.util.List;

import com.thakur.blogify.model.Comment;
import com.thakur.blogify.model.Post;
import com.thakur.blogify.model.User;

public interface CommentService {
	
	void addComment(User sender,Long postId,String message);
	void deleteComment(User sender,Long id);
	List<Comment> getAllComment(Long postId);
	void  updateComment(User sender,Long id,String message);

}
