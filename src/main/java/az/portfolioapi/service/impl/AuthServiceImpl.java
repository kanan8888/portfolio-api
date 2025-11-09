package az.portfolioapi.service.impl;

import az.portfolioapi.exception.custom.refreshToken.RefreshTokenExpiredException;
import az.portfolioapi.exception.custom.refreshToken.RefreshTokenNotFoundException;
import az.portfolioapi.exception.custom.user.UserNotFoundException;
import az.portfolioapi.dto.auth.request.LoginRequest;
import az.portfolioapi.dto.auth.request.RegisterRequest;
import az.portfolioapi.dto.auth.response.TokenResponse;
import az.portfolioapi.dto.auth.response.RegisterResponse;
import az.portfolioapi.mapper.AuthMapper;
import az.portfolioapi.dao.repository.RefreshTokenRepository;
import az.portfolioapi.dao.repository.UserRepository;
import az.portfolioapi.service.AuthService;
import az.portfolioapi.service.JwtTokenService;
import az.portfolioapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenService jwtService;
    private final UserService userService;
    private final UserRepository userRepository;

    @Override
    public RegisterResponse register(RegisterRequest request) {
        return AuthMapper.userResponseToRegisterResponse(
                userService.createUser(
                        AuthMapper.registerRequestToUserRequest(request)
                )
        );
    }

    @Override
    public TokenResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        var user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(()-> new UserNotFoundException(request.getUsername()));

        var jwtAccessToken = jwtService.generateAccessToken(user.getUsername());
        var jwtRefreshToken = jwtService.generateRefreshToken(user);

        return TokenResponse.builder()
                .accessToken(jwtAccessToken)
                .refreshToken(jwtRefreshToken)
                .build();
    }

    @Override
    public TokenResponse refresh(String oldRefreshToken) {
        var refreshToken = refreshTokenRepository.findByTokenWithUser(oldRefreshToken)
                .orElseThrow(()-> new RefreshTokenNotFoundException(oldRefreshToken));

        if (refreshToken.isExpired()) {
            refreshTokenRepository.delete(refreshToken);
            throw new RefreshTokenExpiredException(oldRefreshToken);
        }

        var user = refreshToken.getUser();

        var newAccessToken = jwtService.generateAccessToken(user.getUsername());
        var newRefreshToken = jwtService.generateRefreshToken(user);

        return TokenResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken)
                .build();
    }
}
