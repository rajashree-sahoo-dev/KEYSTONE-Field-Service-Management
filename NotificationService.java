package com.key_stone.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.key_stone.DTO.NotificationDTO;
import com.key_stone.Entity.Notification;
import com.key_stone.Repository.NotificationRepository;
import com.key_stone.Security.EmailService;

@Service
public class NotificationService {
	
//	@Autowired
//	private NotificationRepository notificationRepo;
//	
//	@Autowired
//	private EmailService emailService;
//	
//	public void notification(NotificationDTO notifications) {
//		
//		String eventType=notifications.eventType;
//		String subject=notifications.subject;
//		Set<String>recepientEmail=notifications.recepientEmail;
//		String message=notifications.message;
//		
//		if(recepientEmail=null) {
//		recepientEmail=new HashSet<String>();
//	}
//		
//	Optional<Notification>notification=notificationRepo.findByEventType(notification.getEventType());
//	if(notification.isPresent()) {
//			Notification note=notification.get();
//	}
//	
//	if(receipentEmail==null||recepientEmail.isEmpty()) {
//		return;
//	}
//	
//	for(String email:recepientEmail) {
//		Notification notify=new Notification();
//		
//		notify.setRecipientEmail(email);
//		notify.setSubject(subject);
//		notify.setMessage(message);
//		notify.setEventType(eventType);
//		notify.setSentAt(LocalDateTime.now());
//		notificationRepo.save(notify);
//	}
//	}
	
	@Autowired
	private NotificationRepository notificationRepo;
	
	@Autowired
	private EmailService emailService;
	
	
	public void notification(NotificationDTO notifications) {
		

		
		String eventType=notifications.eventType;
		String subjct= notifications.subject;
		Set <String>recepientEmail=notifications.recepientEmail;
		String message= notifications.message;
		
		if(recepientEmail==null) {
			recepientEmail=new HashSet<String>();
		}
		
		Optional<Notification>notification=notificationRepo.findByEventType(eventType);
		if(notification.isPresent()) {
			Notification note= notification.get();
			
			
		}
		
		if(recepientEmail==null|| recepientEmail.isEmpty()) {
			return;
		}
		
		for(String email:recepientEmail) {
			emailService.notify();
			
			Notification notify=new Notification();
			
			notify.setRecipientEmail(email);
			notify.setSubject(subjct);
			notify.setMessage(message);
			notify.setEventType(eventType);
			notify.setSentAt(LocalDateTime.now());
			notificationRepo.save(notify);
		}
	}
		
	
	private String resolvedRecepient(Notification notifying,Set<String>fallBack) {
		return notifying.getRecipientEmail();
	}
	
	
}
