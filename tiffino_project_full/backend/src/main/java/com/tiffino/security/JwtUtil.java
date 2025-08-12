package com.tiffino.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;

public class JwtUtil {
    private static final String SECRET = System.getenv().getOrDefault("JWT_SECRET","MyVerySecretKeyForTiffino1234567890");
    private static final long EXP = 7 * 24 * 60 * 60 * 1000L;

    public static String generate(String username){
        return Jwts.builder().setSubject(username).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis()+EXP))
                .signWith(SignatureAlgorithm.HS256, SECRET.getBytes()).compact();
    }
}
