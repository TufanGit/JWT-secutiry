package com.hcl.payment.security.service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtService {


    @Value("${security.jwt.secret}")
    private String secret;


    @Value("${security.jwt.issuer}")
    private String issuer;


    @Value("${security.jwt.access-ttl-seconds}")
    private long expirationSeconds;



    private SecretKey getSigningKey(){

        return Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );

    }



    public String generateToken(String email){


        Date now = new Date();

        Date expiry = new Date(
                now.getTime() + (expirationSeconds * 1000)
        );


        return Jwts.builder()

                .subject(email)

                .issuer(issuer)

                .issuedAt(now)

                .expiration(expiry)

                .signWith(getSigningKey())

                .compact();

    }



    public String extractUsername(String token){

        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();

    }



    public boolean isTokenValid(
            String token,
            UserDetails userDetails
    ){

        String username = extractUsername(token);

        return username.equals(userDetails.getUsername())
                && !isTokenExpired(token);

    }
    
    private boolean isTokenExpired(String token){

        Date expiry =
                Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration();


        return expiry.before(new Date());

    }

}
