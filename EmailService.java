package com.key_stone.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.key_stone.DTO.EmailLogsDTO;
import com.key_stone.DTO.ForgotPasswordDTO;
import com.key_stone.Entity.EmailLogs;
import com.key_stone.Entity.UserAuth;
import com.key_stone.Repository.EmailLogRepository;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender javaMail;
	@Autowired
	private EmailLogRepository emailLogsRepo;
	
	public void sentResetPasswordLink(String toEmail,String token) {
		
		SimpleMailMessage message=new SimpleMailMessage();
		message.setTo(toEmail);
		message.setSubject("Reset your Password");
		String resetLink="http://localhost:8080/api/user_auth/reset-password?token="+token;
		message.setText("Click the bellow link to reset ypur password:\n\n"
		                +resetLink+"\n\nThis link  will be expirein 10 min");
		
		javaMail.send(message);
	}
	
	public String notify(EmailLogsDTO email) {
		boolean sentStatus=false;
		try {
			MimeMessage message=javaMail.createMimeMessage();
			MimeMessageHelper helper=new MimeMessageHelper(message,true);
			helper.setTo(email.recipientEmail);
			helper.setSubject(email.subject);
			helper.setText(email.body,true);
			 
			javaMail.send(message);
			sentStatus=true;  
			
		}catch(Exception e) {
			sentStatus=false;
		}
		
		EmailLogs logs=new EmailLogs(email.recipientEmail,email.subject,email.body,email.sentstatus);
		emailLogsRepo.save(logs);
		
	   return sentStatus?"Email sent Successfully":"Email sending failed";
}

	public static String sendResetPasswordEmail(String to, String token) {
		return null;
	}
}
