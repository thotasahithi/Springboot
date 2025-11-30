package com.practise.taskmanagerproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practise.taskmanagerproject.payload.JWTAuthResponse;
import com.practise.taskmanagerproject.payload.LoginDto;
import com.practise.taskmanagerproject.payload.UsersDto;
import com.practise.taskmanagerproject.security.JwtTokenProvider;
import com.practise.taskmanagerproject.services.UserService;

@RestController
@RequestMapping("api/auth")
public class AuthController {
	
	@Autowired
	private UserService userservice;
//	
//	@Autowired
//	private AuthenticationManager authenticationManager;
	@Autowired
	private JwtTokenProvider jwtTokenProvider;
	private final AuthenticationManager authenticationManager;

	public AuthController(AuthenticationManager authenticationManager) {
	    this.authenticationManager = authenticationManager;
	}

	
	@PostMapping("/register")
	public ResponseEntity<UsersDto> createUser(@RequestBody UsersDto userDto) {
//		userservice.createUser(userDto);
//		userRepos.save(users);
		return new ResponseEntity<>(userservice.createUser(userDto),HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<JWTAuthResponse> loginUser(@RequestBody LoginDto loginDto){
		Authentication authentication = 
				authenticationManager.authenticate(
						new UsernamePasswordAuthenticationToken(loginDto.getEmail(),loginDto.getPassword())
				);
		SecurityContextHolder.getContext().setAuthentication(authentication);;
		
		String token = jwtTokenProvider.generateToken(authentication);
//		return  ResponseEntity(new JWTAuthResponse(token));
		JWTAuthResponse response = new JWTAuthResponse(token);

	    return ResponseEntity.ok(response);
	}


	private ResponseEntity<JWTAuthResponse> ResponseEntity(JWTAuthResponse jwtAuthResponse) {
		// TODO Auto-generated method stub
		return null;
	}
}
