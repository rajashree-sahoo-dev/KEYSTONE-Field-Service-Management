package com.key_stone.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.key_stone.DTO.EmailLogsDTO;
import com.key_stone.Entity.EmailLogs;
import com.key_stone.Security.EmailService;

@RestController
@RequestMapping("/api/email_log")
public class EmailLogsController {
	
	@Autowired
	private EmailService emailService;
	
//	@PostMapping("/resetPsswordEmail")
//	public ResponseEntity<String>sendResetPasswordEmail(@RequestParam String to,@PathVariable String token ){
//		String result= EmailService.sendResetPasswordEmail(to, token);
//		return ResponseEntity.ok(result);
//	
//	}
	
		@PostMapping("/resetPasswordEmail")
		public ResponseEntity<String> sendResetPasswordEmail(@RequestParam String to, @RequestParam String token) {
			emailService.sentResetPasswordLink(to, token);
			return ResponseEntity.ok("Reset password email sent");
		}
	
	@PostMapping("/notify")
	public ResponseEntity<String>notification(@RequestBody EmailLogsDTO emailLog){
		String result= emailService.notify(emailLog);
		return ResponseEntity.ok(result);
	}
}






