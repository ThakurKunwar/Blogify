package com.thakur.blogify.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class MailUtils {

	@Autowired
	private JavaMailSender mailSender;
	
	
	
	public void sendMail(String title,String message,String toEmail)
	{
		 SimpleMailMessage mail =new SimpleMailMessage();
		 mail.setTo(toEmail);
		 mail.setSubject(title);
		 mail.setText(message);
		 
		 mailSender.send(mail);
		
	}
	
}
