package com.key_stone.DTO;

import com.key_stone.Enum.Role;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RegisterRequestDTO {
	
	public String firstName;
	public String lastName;
	public String userEmail;
	public String password;
	public String phone;
	public Role role;
}
