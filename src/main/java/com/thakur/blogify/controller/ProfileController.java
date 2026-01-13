package com.thakur.blogify.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.thakur.blogify.model.User;
import com.thakur.blogify.service.PostService;
import com.thakur.blogify.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ProfileController {
	
	@Autowired
	private UserService uService;
	@Autowired
	private PostService pService;
	
	@GetMapping("/profile")
	public String getProfile(Model model,HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		model.addAttribute(user);
		return "ProfileForm";
	}
	
	@GetMapping("/user/{username}")
	public String userProfile(@PathVariable String username,HttpSession session,Model model)
	{
		User user=(User) session.getAttribute("user");
		if(user==null) return "redirect:/login";
		
		User profileUser=uService.userCheck(username);
		
		model.addAttribute("user", user);
		model.addAttribute("profileUser",profileUser);
		model.addAttribute("posts", pService.getAuthorPost(profileUser));
		
		return "UserProfile";
		
		
	}


}
