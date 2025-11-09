package az.portfolioapi.exception.custom.refreshToken;

import az.portfolioapi.exception.custom.common.BaseException;
import org.springframework.http.HttpStatus;

public class RefreshTokenExpiredException extends BaseException {

    public RefreshTokenExpiredException() {
        super(
                "error.refresh.token.expired",
                "Refresh token expired",
                HttpStatus.UNAUTHORIZED,
                null
        );
    }

    public RefreshTokenExpiredException(String token) {
        super(
                "error.refresh.token.expired",
                String.format("Refresh token expired: %s", maskToken(token)),
                HttpStatus.UNAUTHORIZED,
                null
        );
    }


    private static String maskToken(String token) {
        if (token == null || token.length() < 8) return "*****";
        return token.substring(0, 4) + "..." + token.substring(token.length() - 4);
    }
}
