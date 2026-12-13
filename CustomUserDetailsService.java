package com.key_stone.Security;

import java.util.Collections;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.key_stone.Entity.UserAuth;
import com.key_stone.Enum.Permissions;
import com.key_stone.Repository.UserAuthRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	
	@Autowired
    private UserAuthRepository userRepo;

	public UserDetails loadByUserEmail(String userEmail) {
        UserAuth user = userRepo.findByUserEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Set<Permissions> permission = RoleBasedPermissions.getRoleBasedPermissions()
                .get(user.getRole());

        return new org.springframework.security.core.userdetails.User(
                user.getUserEmail(), user.getPassword(), Collections.emptyList());      
    }

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return null;
	}

}