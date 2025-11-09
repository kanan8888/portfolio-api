package az.portfolioapi.util;

import az.portfolioapi.config.properties.JwtProperties;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public final class RefreshTokenCookieUtil {

    private final JwtProperties jwtProperties;
    private static final String REFRESH_TOKEN_NAME = "refresh_token";


    public void addRefreshToken(HttpServletResponse response, String token) {
        int maxAgeInSeconds = convertExpirationToSeconds(jwtProperties.getRefreshTokenExpiration());

        var cookie = new Cookie(REFRESH_TOKEN_NAME, token);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath(jwtProperties.getRefreshTokenPath());
        cookie.setMaxAge(maxAgeInSeconds);

        response.addCookie(cookie);
    }

    public String getRefreshToken(HttpServletRequest request) {
        if (request.getCookies() == null) return null;
        for (Cookie cookie : request.getCookies()) {
            if (REFRESH_TOKEN_NAME.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }
        return null;
    }

    public void deleteRefreshToken(HttpServletResponse response) {
        Cookie cookie = new Cookie(REFRESH_TOKEN_NAME, null);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath(jwtProperties.getRefreshTokenPath());
        cookie.setMaxAge(0);
        response.addCookie(cookie);
    }

    public void updateRefreshToken(HttpServletResponse response, String token) {
        deleteRefreshToken(response);
        addRefreshToken(response, token);
    }


    private int convertExpirationToSeconds(long millis) {
        long seconds = millis / 1000;
        if (seconds > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Refresh token expiration too large for cookie max age");
        }
        return (int) seconds;
    }
}
