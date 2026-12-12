package hr.algebra.brjakpo._2026.project.kebabrerstaurant.service;

import hr.algebra.brjakpo._2026.project.kebabrerstaurant.model.User;
import hr.algebra.brjakpo._2026.project.kebabrerstaurant.repository.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JwtService {

	private final UserRepository userRepository;
	
	@Value("${jwt.secret}")
	private String secret;

	@Value("${jwt.access.expiration}")
	private long accessTokenExpiration;

	private Key getSigningKey() {
		return Keys.hmacShaKeyFor(secret.getBytes());
	}

	public String generateAccessToken(String username) {

		  User user = userRepository.findByUsername(username)
		            .orElseThrow();
		
		return Jwts.builder().setSubject(username).claim("role",
						user.getRoles().stream().map(r -> r.getName()).collect(Collectors.joining(", ")))
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + accessTokenExpiration))
				.signWith(getSigningKey(), SignatureAlgorithm.HS256).compact();  // compact -> convert to string
	}
	
	public String extractUsername(String token) {
	    return Jwts.parser()
	            .setSigningKey(getSigningKey())
	            .build()
	            .parseClaimsJws(token)
	            .getBody()
	            .getSubject();
	}

	public boolean isTokenValid(String token) {
	    try {
	        Jwts.parser()
	                .setSigningKey(getSigningKey())
	                .build()
	                .parseClaimsJws(token);
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	public Claims extractAllClaims(String token) {
	    return Jwts.parser()
	            .setSigningKey(getSigningKey())
	            .build()
	            .parseClaimsJws(token)
	            .getBody();
	}

}