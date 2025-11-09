package az.portfolioapi.service;

import az.portfolioapi.dao.entity.UserEntity;
import org.springframework.security.core.userdetails.UserDetails;

public interface JwtTokenService {

    String generateAccessToken(String username);
    String generateRefreshToken(UserEntity user);
    boolean isTokenValid(String token, UserDetails userDetails);
    String extractUsername(String token);
}
