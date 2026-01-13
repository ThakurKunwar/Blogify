package com.thakur.blogify.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.thakur.blogify.model.Comment;
import com.thakur.blogify.model.Post;
import com.thakur.blogify.model.User;
import com.thakur.blogify.service.PostService;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	
	@Autowired
	private PostService pService;
	
	@GetMapping("/home")
	public String getHome(Model model,HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		model.addAttribute("user",user);
		model.addAttribute("post", new Post());
		model.addAttribute("posts",pService.getAllPost());
		return "Home";
		
	}

}
