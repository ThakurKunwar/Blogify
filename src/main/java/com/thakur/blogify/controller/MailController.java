package com.thakur.blogify.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.thakur.blogify.model.User;
import com.thakur.blogify.utils.MailUtils;

import jakarta.servlet.http.HttpSession;

@Controller
public class MailController {
	
	@Autowired
	private MailUtils utils;
	
	
	@GetMapping("/mail")
	public String getMail(HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		return "MailForm";
	}
	
	@PostMapping("/mail")
	public String postMail(@RequestParam String toEmail,@RequestParam String title,@RequestParam String message,HttpSession session,Model model)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		utils.sendMail(title, message, toEmail);
		model.addAttribute("sucess","mail send successfully");
		return "MailForm";
		
		
	}
}
