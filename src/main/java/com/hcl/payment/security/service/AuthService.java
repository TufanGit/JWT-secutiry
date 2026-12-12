package com.hcl.payment.security.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hcl.payment.enums.Role;
import com.hcl.payment.exception.CustomException;
import com.hcl.payment.security.dto.LoginRequest;
import com.hcl.payment.security.dto.LoginResponse;
import com.hcl.payment.security.dto.SignupRequest;
import com.hcl.payment.security.dto.SignupResponse;
import com.hcl.payment.security.entity.User;
import com.hcl.payment.security.repository.UserRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class AuthService {


    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

	public SignupResponse signup(SignupRequest request) {

		if (userRepository.existsByEmail(request.getEmail())) {

			throw new CustomException("Email already registered", 400);

		}

		if (userRepository.existsByMobile(request.getMobile())) {

			throw new CustomException("Mobile already registered", 400);

		}

		User user = User.builder()

				.firstName(request.getFirstName()).lastName(request.getLastName()).email(request.getEmail())
				.mobile(request.getMobile())

				// BCrypt encryption
				.password(passwordEncoder.encode(request.getPassword()))

				.role(Role.ROLE_USER)

				.enabled(true)

				.accountNonLocked(true)

				.emailVerified(false)

				.build();

		userRepository.save(user);

		return new SignupResponse("User registered successfully");

	}
    
	public LoginResponse login(LoginRequest request) {

		try {

			authenticationManager.authenticate(

					new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())

			);

		} catch (Exception ex) {

			throw new CustomException("Invalid email or password", 401);

		}

		String token = jwtService.generateToken(request.getEmail());

		return new LoginResponse(token, "Bearer");

	}


}
