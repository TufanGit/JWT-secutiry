package com.hcl.payment.security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.hcl.payment.security.entity.PasswordResetToken;


public interface PasswordResetTokenRepository 
        extends JpaRepository<PasswordResetToken, Long>{


    Optional<PasswordResetToken> findByToken(String token);


    @Modifying
    @Query("delete from PasswordResetToken p where p.email = :email")
    void deleteByEmail(String email);

}
