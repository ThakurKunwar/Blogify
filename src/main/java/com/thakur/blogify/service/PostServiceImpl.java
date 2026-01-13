package com.thakur.blogify.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.thakur.blogify.model.Post;
import com.thakur.blogify.model.User;
import com.thakur.blogify.repository.PostRepository;

@Service
public class PostServiceImpl implements PostService {

	@Autowired
	private PostRepository pRepo;
	
	@Override
	public void addPost(Post post,User author) {
		post.setAuthor(author);
		pRepo.save(post);
		
		
	}
	@Override
	public void deletePost(Long postId, User author) {
		Post post=pRepo.findById(postId).orElse(null);
		if(post==null)return;
		if(post.getAuthor().getId().equals(author.getId()))
		{
			pRepo.deleteById(postId);
		}
		
	}
	@Override
	public List<Post> getAllPost() {
		return pRepo.findAllByOrderByCreatedAtDesc();
	}
	@Override
	public List<Post> getAuthorPost(User author) {
		return pRepo.findByAuthorOrderByCreatedAtDesc(author);
	}
	@Override
	public List<Post> searchByTitle(String title) {
		return pRepo.findByTitleContainingIgnoreCase(title);
	}
	@Override
	public List<Post> searchByAuthor(String username) {
		return pRepo.findByAuthor_UsernameContainingIgnoreCase(username);
	}
	
	@Override
	public Post getPostById(Long postId) {
		return pRepo.findById(postId).orElseThrow(() -> new RuntimeException("post now found"));
	}
}
