package com.key_stone.Security;


import org.springframework.stereotype.Component;
import com.key_stone.Entity.UserAuth;
import com.key_stone.Enum.Permissions;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;


@Component
public class JwtTokenUtil {

    private final Key key;
    private final long validateToken = 12 * 60 * 60 * 1000L;

    public JwtTokenUtil() {
        String secret = System.getenv("JWT_SECRET");
        if (secret == null || secret.isEmpty()) {
            secret = "Replace this place with a secret key"; 
        }
        key = Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(UserAuth user) {
        Map<String, Object> claim = new HashMap<>();
        claim.put("role", user.getRole().name()); 
        
        Set<Permissions>permision=RoleBasedPermissions.getRoleBasedPermissions().get(user.getRole());
        
        Date now = new Date();
        Date expire = new Date(now.getTime() + validateToken);

        return Jwts
        		.builder()
                .setClaims(claim)
                .setSubject(user.getUserEmail())
                .setIssuedAt(now)
                .setExpiration(expire)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
    
    public boolean validateTokens(String token) {
    	try {
    		Jwts.parserBuilder()
    		.setSigningKey(key)
    		.build()
    		.parseClaimsJws(token);
    		return true;
    	}catch(Exception e) {
    		return false;
    	}
    }
    
    public Claims getClaim(String token) {
    	return Jwts.parserBuilder()
    			.setSigningKey(key)
    			.build()
    			.parseClaimsJws(token)
    			.getBody();
    }
    
    public String getUserEmail(String token) {
    	return getClaim(token).getSubject();
    }  
    
    public String extractToken(String header) {
    	if(header!=null && header.startsWith("Bearer")) {
    		return header.substring(7);
    	}
    	return null;
    } 
    
    
    
    
}
