package com.thakur.blogify.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.thakur.blogify.model.Comment;
import com.thakur.blogify.model.Post;
import com.thakur.blogify.model.User;
import com.thakur.blogify.service.CommentService;
import com.thakur.blogify.service.PostService;

import jakarta.servlet.http.HttpSession;

@Controller
public class PostController {
	
	@Autowired
	private PostService pService;
	
	@Autowired
	private CommentService cService;
	
	@PostMapping("/post/create")
	public String createPost(@ModelAttribute Post post,HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null) return "redirect:/login";
		
		pService.addPost(post, user);
		return "redirect:/home";
	}
	@GetMapping("/mypost")
	public String myPost(HttpSession session,Model model)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		
		model.addAttribute("mypost", pService.getAuthorPost(user));
		return "MyPost";
	}
	
	@GetMapping("/post/{id}")
	public String viewPost(HttpSession session,Model model,@PathVariable Long id)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		
		Post post=pService.getPostById(id);
		
		model.addAttribute("post",post);
		model.addAttribute("user",user);
		model.addAttribute("newComment",new Comment());
		
		return "PostDetail";
		
	}
	
	
	
	@PostMapping("/post/{id}/delete")
	public String deletePost(@PathVariable Long id,HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		pService.deletePost(id, user);
		return "redirect:/home";
		
	}
	@GetMapping("/post/search")
	public String searchPost(@RequestParam String title,Model model,HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		
		model.addAttribute("user", new User());
		model.addAttribute("post",new Post());
		model.addAttribute("posts",pService.searchByTitle(title));
		
		return "Home";
	}
	@GetMapping("/post/user")
	public String searchUser(@RequestParam String username,Model model,HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return"redirect:/login";
		model.addAttribute("user",new User());
		model.addAttribute("post",new Post());
		model.addAttribute("posts", pService.searchByAuthor(username));
	
		return "Home";
	}
	
	@PostMapping("/post/{id}/comment")
	public String addComment(@PathVariable Long id,@RequestParam String message,HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		
		if(user==null) return "redirect:/login";
		
		cService.addComment(user, id, message);
		
		return "redirect:/post/{id}";
	}
	
	@PostMapping("/post/{postId}/comment/{id}/delete")
	public String deleteComment(@PathVariable Long id,@PathVariable Long postId,HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		cService.deleteComment(user, id);
		return "redirect:/post/{postId}";
	}
	
	
}
