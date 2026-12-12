package com.hcl.payment.security.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hcl.payment.security.dto.LoginRequest;
import com.hcl.payment.security.dto.LoginResponse;
import com.hcl.payment.security.dto.SignupRequest;
import com.hcl.payment.security.dto.SignupResponse;
import com.hcl.payment.security.service.AuthService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {


    private final AuthService authService;



	@PostMapping("/signup")
	public ResponseEntity<SignupResponse> signup(@Valid @RequestBody SignupRequest request) {

		return ResponseEntity.ok(authService.signup(request));

	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {

		return ResponseEntity.ok(authService.login(request));

	}
}
