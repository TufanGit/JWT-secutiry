package com.hcl.payment.security.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
@Table(name = "password_reset_tokens", schema = "payment")
public class PasswordResetToken {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true)
    private String token;


    @Column(nullable = false)
    private String email;


    @Column(nullable = false)
    private LocalDateTime expiryDate;


}
