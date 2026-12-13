package com.key_stone.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.key_stone.DTO.NotificationDTO;
import com.key_stone.Service.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/notification")
@RequiredArgsConstructor
public class NotificationController {
	
	@Autowired
	private NotificationService notificationService;
	
	@PostMapping("/send")
	public ResponseEntity<String>sendNotifivcation(@RequestBody NotificationDTO notification){
		notificationService.notification(notification);
		return ResponseEntity.ok("Notification sent Successsfully");
	}

}
