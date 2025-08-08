package com.jwt;
import java.util.Base64;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {

	@Autowired
	Environment env;

	public String tokenGenerator(String userData) {		
		String tokenSecret = env.getProperty("token.secret");
		byte[] secretKeyBytes = Base64.getEncoder().encode(tokenSecret.getBytes());
        SecretKey secretKey = Keys.hmacShaKeyFor(secretKeyBytes);
		
		return Jwts.builder()
			    .subject(userData)
			    .expiration(new Date(System.currentTimeMillis() + 60*1000 * 60 * 60))
			    .issuedAt(new Date(System.currentTimeMillis()))
			    .signWith(secretKey)
			    .compact();
	}
	
	
	public String isValidToken(String token) {
		
		 
		try {
            byte[] secretKeyBytes = Base64.getEncoder().encode(env.getProperty("token.secret").getBytes());
            SecretKey key = Keys.hmacShaKeyFor(secretKeyBytes);
            
            
			JwtParser parser = Jwts.parser()
                    .verifyWith(key)
                    .build();
            return parser.parseSignedClaims(token).getPayload().getSubject();
        } catch (Exception ex) {
        	return null;
        }
	}

}

