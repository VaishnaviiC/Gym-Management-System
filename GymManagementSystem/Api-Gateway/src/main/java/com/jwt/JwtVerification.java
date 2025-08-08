package com.jwt;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import io.jsonwebtoken.Jwts;
import reactor.core.publisher.Mono;

import javax.crypto.SecretKey;

import org.springframework.core.env.Environment;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;

import io.jsonwebtoken.JwtParser;

import io.jsonwebtoken.security.Keys;

@Component
public class JwtVerification extends AbstractGatewayFilterFactory<JwtVerification.Config> {

	@Autowired
	Environment environment;

	public JwtVerification() {
		super(Config.class);
	}

	public static class Config {
		private String roleKeys;

		public String getRoleKeys() {
			return roleKeys;
		}

		public void setRoleKeys(String roleKeys) {
			this.roleKeys = roleKeys;
		}

		public List<String> getRoleKeyList() {
			return Arrays.stream(roleKeys.split(":")).map(String::trim).collect(Collectors.toList());
		}
	}

	@Override
	public List<String> shortcutFieldOrder() {
		return Collections.singletonList("roleKeys");
	}

//	@Override
//	public GatewayFilter apply(Config config) {
//		// TODO Auto-generated method stub
//		return (exchange, chain) -> {
//			ServerHttpRequest request = exchange.getRequest();
//			if (!request.getHeaders().containsKey(org.springframework.http.HttpHeaders.AUTHORIZATION)) {
//				return onError(exchange, "Invalid Credentials", HttpStatus.UNAUTHORIZED);
//			}
//			String authorizationHeader = request.getHeaders().get(HttpHeaders.AUTHORIZATION).get(0);
//			String token = authorizationHeader.replace("Bearer", "").trim();
//			String userName = isValidToken(token);
//			System.out.println(userName);
//			System.out.println(config.getRoleKeys());
//
//			String role = userName.split(":")[1].trim();
//			
//			if (userName == null || userName.isEmpty() || !config.getRoleKeys().contains(role.toUpperCase())) {
//				return onError(exchange, "Invalid Credentials", HttpStatus.UNAUTHORIZED);
//			}
//
//			ServerHttpRequest modifiedRequest = request.mutate().header("userdata", userName).build();
//
//			return chain.filter(exchange.mutate().request(modifiedRequest).build());
//		};
//	}

	@Override
	public GatewayFilter apply(Config config) {
		return (exchange, chain) -> {
			ServerHttpRequest request = exchange.getRequest();

			if (!request.getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
				return onError(exchange, "Invalid Credentials", HttpStatus.UNAUTHORIZED);
			}

			String authorizationHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
			String token = authorizationHeader.replace("Bearer", "").trim();
			String userName = isValidToken(token);

			System.out.println("User: " + userName);
			System.out.println("Configured roles: " + config.getRoleKeys());

			if (userName == null || userName.isEmpty()) {
				return onError(exchange, "Invalid Credentials", HttpStatus.UNAUTHORIZED);
			}

			String role = userName.split(":")[1].trim();
			List<String> allowedRoles = config.getRoleKeyList();
			System.out.println("Configured roles: " + allowedRoles);

			if (allowedRoles.stream().noneMatch(r -> r.equalsIgnoreCase(role))) {
				return onError(exchange, "Access Denied for role: " + role, HttpStatus.UNAUTHORIZED);
			}

			ServerHttpRequest modifiedRequest = request.mutate().header("userdata", userName).build();

			return chain.filter(exchange.mutate().request(modifiedRequest).build());
		};
	}

	private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
		ServerHttpResponse response = exchange.getResponse();
		response.setStatusCode(HttpStatus.UNAUTHORIZED);
		DataBufferFactory bufferFactory = response.bufferFactory();
		DataBuffer buffer = bufferFactory.wrap(err.getBytes(StandardCharsets.UTF_8));
		return response.writeWith(Mono.just(buffer));

	}

	private String isValidToken(String token) {
		try {
			byte[] secretKeyBytes = Base64.getEncoder().encode(environment.getProperty("token.secret").getBytes());
			SecretKey key = Keys.hmacShaKeyFor(secretKeyBytes);

			JwtParser parser = Jwts.parser().verifyWith(key).build();
			return parser.parseSignedClaims(token).getPayload().getSubject();
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
			return null;
		}
	}

}
