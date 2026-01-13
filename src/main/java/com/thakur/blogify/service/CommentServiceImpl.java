package com.thakur.blogify.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.thakur.blogify.model.Comment;
import com.thakur.blogify.model.Post;
import com.thakur.blogify.model.User;
import com.thakur.blogify.repository.CommentRepository;

@Service
public class CommentServiceImpl implements CommentService{
	@Autowired
	private CommentRepository cRepo;
	
	@Autowired
	private PostService pService;
	
	@Override
	public void addComment(User sender, Long postId, String message) {
		
		if(sender==null || sender.getId()==null)
		{
			throw new RuntimeException("user must be logged in");
		}
		if(message==null || message.isBlank())
		{
			throw new RuntimeException("message is empty");
		}
		Post post=pService.getPostById(postId);
		Comment comment=new Comment();
		comment.setSender(sender);
		comment.setPost(post);
		comment.setMessage(message.trim());
		
		cRepo.save(comment);
		
	}
	@Override
	public void deleteComment(User sender, Long id) {
		Comment comment=cRepo.findById(id).orElse(null);
		if(comment==null) return;
		
		if(comment.getSender()!=null && comment.getSender().getId().equals(sender.getId()))
		{
			cRepo.delete(comment);
			
		}
		
		
		
	}
	@Override
	public List<Comment> getAllComment(Long postId) {
		Post post=pService.getPostById(postId);
		if(post==null) throw new RuntimeException("post is null");
		
		return cRepo.findByPostOrderByCreatedAtDesc(post);
	}
	@Override
	public void updateComment(User sender, Long id, String message) {
		
		Comment comment=cRepo.findById(id).orElse(null);
		if(comment==null)return;
		
		if(comment.getSender().getId().equals(sender.getId()))
		{
			if(message!=null && !message.isBlank())
			{
				comment.setMessage(message);
				cRepo.save(comment);
			}
		}
		
	}
	


}
