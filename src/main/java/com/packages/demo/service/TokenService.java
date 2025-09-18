package com.packages.demo.service;

import ch.qos.logback.core.util.TimeUtil;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.packages.demo.annotation.ClassInfo;
import com.packages.demo.libs.constant.TokenPayloadFields;
import com.packages.demo.libs.utils.UserDetail;
import org.apache.commons.codec.digest.DigestUtils;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.converter.RsaKeyConverters;
import org.apache.commons.io.IOUtils;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.UUID;


@Slf4j
@Service
@ClassInfo(
        nameClass = "JWT Token Service",
        actionClass = "generate access token, refresh token, verify token base user info")
public class TokenService {
    @Value("${jwt.private.key_path}")
    private String jwtPrivateKeyPath;
    @Value("${jwt.public.key_path}")
    private String jwtPublicKeyPath;

    private Long accessTokenExpirationTime = 60L;
    private Long refreshTokenExpirationTime = 10080L;
    private RSAPrivateKey privateKey;
    private RSAPublicKey publicKey;

    private void getKeys() {
        try {
            if (privateKey == null) {
                String privateKeyContent = IOUtils.toString(new FileInputStream(jwtPrivateKeyPath), StandardCharsets.UTF_8);
                privateKey = RsaKeyConverters.pkcs8().convert(new ByteArrayInputStream(privateKeyContent.getBytes()));
            }
            if (publicKey == null) {
                String publicKeyContent = IOUtils.toString(new FileInputStream(jwtPublicKeyPath), StandardCharsets.UTF_8);
                publicKey = RsaKeyConverters.x509().convert(new ByteArrayInputStream(publicKeyContent.getBytes()));
            }
        } catch (IOException e) {
            log.error("Error while reading keys", e);
        }
    }

    public String signAccessToken(String username, List<String> role, Long userId) {
        getKeys();
        Date expiresAt = Date.from(Instant.now().plus(accessTokenExpirationTime, ChronoUnit.MINUTES));
        return Jwts.builder()
                .setSubject("user")
                .setIssuedAt(Date.from(Instant.now()))
                .setExpiration(expiresAt)
                .claim(TokenPayloadFields.AUTH_USERNAME,username)
                .claim(TokenPayloadFields.AUTH_ROLES,role)
                .claim(TokenPayloadFields.AUTH_USER_ID,userId)
                .signWith(privateKey, SignatureAlgorithm.RS256)
                .compact();
    }

    public String signRefreshToken() {
        String nowString = String.valueOf(LocalDateTime.now());
        String radomString = DigestUtils.sha256Hex(UUID.randomUUID().toString());
        return nowString + radomString;
    }

    public LocalDateTime getRefreshTokenExpirationLocalDateTime() {
        return LocalDateTime.now().minusMinutes(refreshTokenExpirationTime);
    }

    public UserDetail verify(String token) {
        getKeys();
        Algorithm algorithm = Algorithm.RSA256(publicKey, null);
        DecodedJWT decodedJWT = JWT.require(algorithm)
                .build().verify(token);
        return new UserDetail(decodedJWT);
    }
}
