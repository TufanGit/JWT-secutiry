package com.hcl.payment.security.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hcl.payment.exception.CustomException;
import com.hcl.payment.security.dto.ChangePasswordRequest;
import com.hcl.payment.security.entity.PasswordResetToken;
import com.hcl.payment.security.entity.User;
import com.hcl.payment.security.repository.PasswordResetTokenRepository;
import com.hcl.payment.security.repository.UserRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class PasswordResetService {


    private final UserRepository userRepository;

    private final PasswordResetTokenRepository tokenRepository;

    private final PasswordEncoder passwordEncoder;



    @Transactional
    public String forgotPassword(String email){


        User user =
            userRepository.findByEmail(email)
            .orElseThrow(
                () -> new CustomException(
                        "User not found", 400
                )
            );


        tokenRepository.deleteByEmail(email);



        PasswordResetToken resetToken =
                new PasswordResetToken();


        resetToken.setEmail(email);

        resetToken.setToken(
                UUID.randomUUID().toString()
        );


        resetToken.setExpiryDate(
                LocalDateTime.now()
                .plusMinutes(15)
        );


        tokenRepository.save(resetToken);



        return resetToken.getToken();

    }





    public String resetPassword(
            String token,
            String newPassword
    ){


        PasswordResetToken resetToken =
                tokenRepository.findByToken(token)
                .orElseThrow(
                    () -> new CustomException(
                            "Invalid token", 400
                    )
                );



        if(resetToken.getExpiryDate()
                .isBefore(LocalDateTime.now())){


            throw new RuntimeException(
                    "Token expired"
            );

        }



        User user =
            userRepository.findByEmail(
                    resetToken.getEmail()
            )
            .get();



        user.setPassword(
                passwordEncoder.encode(newPassword)
        );


        userRepository.save(user);


        tokenRepository.delete(resetToken);



        return "Password updated successfully";

    }

	public void changePassword(ChangePasswordRequest request) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		String email = authentication.getName();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new CustomException("User not found", 404));

		if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {

			throw new CustomException("Current password is incorrect", 401);
		}

		if (!request.getNewPassword().equals(request.getConfirmPassword())) {

			throw new CustomException("New password and confirm password do not match", 400);
		}

		if (passwordEncoder.matches(request.getNewPassword(), user.getPassword())) {

			throw new CustomException("New password cannot be the same as the current password", 400);
		}

		user.setPassword(passwordEncoder.encode(request.getNewPassword()));

		userRepository.save(user);

	}

}
