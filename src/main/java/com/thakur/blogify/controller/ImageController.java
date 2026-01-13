package com.thakur.blogify.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.thakur.blogify.model.User;

import jakarta.servlet.http.HttpSession;

@Controller
public class ImageController {
	@GetMapping("/upload")
	public String getImageForm(HttpSession session)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		return "UploadForm";
	}
	@PostMapping("/upload")
	public String postImage(HttpSession session,@RequestParam("image") MultipartFile image,Model model)
	{
		User user=(User) session.getAttribute("user");
		if(user==null)return "redirect:/login";
		
		try {
			Files.copy(image.getInputStream(), Path.of("src/main/resources/static/images/"+image.getOriginalFilename()),StandardCopyOption.REPLACE_EXISTING);
			model.addAttribute("message","upload successfull:)");
			return "UploadForm";
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		model.addAttribute("message","upload unsuccessful:(");
		return "UploadForm";
		
		
	}
	
	@GetMapping("/gallery")
	public String showGallery(Model model)
	{
		String[] imgList=new File("src/main/resources/static/images/").list()  ;
		model.addAttribute("imgList",imgList);
		return "GalleryForm";
	}
}
