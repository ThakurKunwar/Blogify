package com.thakur.blogify.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.thakur.blogify.model.User;
import com.thakur.blogify.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {
	
	@Autowired
	private UserService uService;
	
	
	@GetMapping({"/","/login"})
	public String getLogin(Model model)
	{
		model.addAttribute("user", new User());
		return "LoginForm";
	}
	@GetMapping("/register")
	public String getSignup(Model model)
	{
		model.addAttribute("user", new User());
		return "SignupForm";
	}
	@PostMapping("/register")
	public String postSignup(@ModelAttribute User u,Model model)
	{
		if(u.getFname().isBlank()||u.getLname().isBlank()||u.getPassword().isBlank()||u.getConfirmPassword().isBlank())
		{
			model.addAttribute("blank", "you know what you did there");
			return "SignupForm";
		}
		
		User user=uService.userCheck(u.getUsername());
		if(user!=null)
		{
			model.addAttribute("error","username already exist!!");
			return "SignupForm";
		}
		if(!u.getPassword().equals(u.getConfirmPassword()))
		{
			model.addAttribute("message", "password doesnot match!!");
			return "SignupForm";
		}
		uService.addUser(u);
		model.addAttribute("success","username successfully created!!");
		return "redirect:/login";
	}
	@PostMapping("/login")
	public String postLogin(@ModelAttribute User u,HttpSession session,Model model)
	{
		
		User user=uService.Login(u.getUsername(),u.getPassword());
		if(user==null)
		{
			model.addAttribute("error", "invalid username or password!!");
			return "LoginForm";
		}
		session.setAttribute("user", user);
		return "redirect:/home";
	}
	@GetMapping("/logout")
	public String getOut(HttpSession session)
	{
		session.invalidate();
		return "redirect:/login";
	}
	
	
	

}
