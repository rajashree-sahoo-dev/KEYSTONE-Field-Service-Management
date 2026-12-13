package com.key_stone.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.key_stone.DTO.AuthResponse;
import com.key_stone.DTO.ForgotPasswordDTO;
import com.key_stone.DTO.LoginRequestDTO;
import com.key_stone.DTO.LogoutRequestDTO;
import com.key_stone.DTO.RegisterRequestDTO;
import com.key_stone.DTO.ResetPasswordDTO;
import com.key_stone.Entity.UserAuth;
import com.key_stone.Repository.UserAuthRepository;
import com.key_stone.Security.EmailService;
import com.key_stone.Security.JwtTokenUtil;
import com.key_stone.Security.TokenKillService;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserAuthService {
	
	@Autowired
	private UserAuthRepository userRepo;
	@Autowired
	private JwtTokenUtil jwtUtil;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private EmailService emailService;
	@Autowired
	private TokenKillService tokenKillService;
	
	
	public AuthResponse register(RegisterRequestDTO register) {
	
		Optional<UserAuth>existingUser=userRepo.findByUserEmail(register.userEmail);
		if(existingUser.isPresent()) {
			throw new RuntimeException("User already exist");
		}
		UserAuth user=new UserAuth();
		
		
		user.setFirstName(register.firstName);
		user.setLastName(register.lastName);
		user.setUserEmail(register.userEmail);
		user.setPassword(passwordEncoder.encode(register.password));
		user.setPhone(register.phone);
		user.setRole(register.role);
		userRepo.save(user);
		
		String token=jwtUtil.generateToken(user);
		return new AuthResponse(token,"User register sucessfully");
		
	}
	public String login(LoginRequestDTO login) {
		
		UserAuth user=userRepo.findByUserEmail(login.userEmail)
				.orElseThrow(()->new RuntimeException("User not found"));
		if(!passwordEncoder.matches(login.password, user.getPassword())) {	
		throw new RuntimeException("Invalid credential");
	}
	return jwtUtil.generateToken(user);
	}
	
	public void forgotPassword(ForgotPasswordDTO forgotPassword) {
		UserAuth user=userRepo.findByUserEmail(forgotPassword.userEmail)
							  .orElseThrow(()-> new RuntimeException("User not found"));
		
		String token=UUID.randomUUID().toString();
		
		user.setResetToken(token);	
		user.setResetTokenExpire(new Date(System.currentTimeMillis()+10*60*1000));
		
		userRepo.save(user);
		System.out.println("Reset Password"+token);
		
		String resetPasswordLink="http://localhost:8080/auth/reset-password?token="+token;
		emailService.sentResetPasswordLink(user.getUserEmail(),resetPasswordLink);
	}
	
	public void resetPassword(ResetPasswordDTO resetpassword) {
		UserAuth user=userRepo.findByResetToken(resetpassword.token)
				              .orElseThrow(()->new RuntimeException("Invalid password"));
		
		if(user.getResetTokenExpire().before(new Date())) {
			throw new RuntimeException("Reset Password Link Expired");
		}
		user.setPassword(passwordEncoder.encode(resetpassword.newPassword));
		user.setResetTokenExpire(null);
		
		
		userRepo.save(user);
	}
	
//	public String logout(HttpServletRequest request) {
//		
//		String header=request.getHeader("Authorization");
//		String token=jwtUtil.extractToken(header);
//		
//		if(token != null) {
//			tokenKillService.blockListToken(token);
//		}
//		return "Logged out successfully";
//		
//	}
	public String logout(LogoutRequestDTO logout) {

	    UserAuth user = userRepo.findByUserEmail(logout.userEmail)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    if (!passwordEncoder.matches(logout.password, user.getPassword())) {
	        throw new RuntimeException("Invalid credential");
	    }

	    return "Logged out successfully";
	}
}

