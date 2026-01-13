package com.thakur.blogify.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.thakur.blogify.configuration.SecurityConfig;
import com.thakur.blogify.model.User;
import com.thakur.blogify.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class SettingsController {
	
	@Autowired
	private SecurityConfig passwordEncoder;
	
	@Autowired
	private UserService uService;
	
	@GetMapping("/settings")
	public String getSettings(HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null) return "redirect:/login";
		
		return "SettingsForm";
	}
	
	@GetMapping("/settings/change-password")
	public String getChangePassword(HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null) return "redirect/login";
		
		
		
		
		
		return "PasswordForm";
	}
	
	@PostMapping("/settings/change-password")
	public String postChangePassword(HttpSession session,Model model,@RequestParam String oldPassword,@RequestParam String newPassword,@RequestParam String confirmPassword)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		
		if(!passwordEncoder.passwordEncoder().matches(oldPassword, user.getPassword()))
				{
			  model.addAttribute("error", "incorrect old password");
			  return "PasswordForm";
				}
		if(!newPassword.equals(confirmPassword))
		{
			model.addAttribute("message", "password mismatch");
			return "PasswordForm";
			
		}
		
		user.setPassword(passwordEncoder.passwordEncoder().encode(newPassword));
		uService.updateUser(user);
		
		
	    model.addAttribute("success", "password changed successfully");
		return "PasswordForm";
	}

}
