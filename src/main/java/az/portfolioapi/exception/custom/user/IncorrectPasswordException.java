package az.portfolioapi.exception.custom.user;

import az.portfolioapi.exception.custom.common.BaseException;
import org.springframework.http.HttpStatus;

public class IncorrectPasswordException extends BaseException {

    public IncorrectPasswordException(String username) {
        super(
                "error.user.password.incorrect",
                String.format("Incorrect password attempt for username: '%s'", username),
                HttpStatus.UNAUTHORIZED,
                null
        );
    }
}
