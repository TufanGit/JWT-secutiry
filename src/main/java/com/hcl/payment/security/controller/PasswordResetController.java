package com.hcl.payment.security.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hcl.payment.security.dto.ChangePasswordRequest;
import com.hcl.payment.security.dto.ForgotPasswordRequest;
import com.hcl.payment.security.dto.ResetPasswordRequest;
import com.hcl.payment.security.service.PasswordResetService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/reset")
@RequiredArgsConstructor
public class PasswordResetController {


    private final PasswordResetService passwordResetService;



    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(
            
            @Valid @RequestBody ForgotPasswordRequest request
            
    ){


        String token =
                passwordResetService.forgotPassword(
                        request.getEmail()
                );


        return ResponseEntity.ok(
                "Password reset token generated: " + token
        );

    }




    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            
            @Valid @RequestBody ResetPasswordRequest request
            
    ){


        String response =
                passwordResetService.resetPassword(
                        request.getToken(),
                        request.getNewPassword()
                );


        return ResponseEntity.ok(response);

    }
    
    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(
            @Valid @RequestBody ChangePasswordRequest request
    ){

    	passwordResetService.changePassword(request);

        return ResponseEntity.ok(
                "Password changed successfully."
        );
    }

}
