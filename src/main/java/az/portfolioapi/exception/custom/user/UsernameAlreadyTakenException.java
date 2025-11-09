package az.portfolioapi.exception.custom.user;

import az.portfolioapi.exception.custom.common.BaseException;
import org.springframework.http.HttpStatus;

public class UsernameAlreadyTakenException extends BaseException {

    public UsernameAlreadyTakenException(String username) {
        super(
                "error.user.username.already.taken",
                String.format("The username '%s' is already taken", username),
                HttpStatus.CONFLICT,
                null
        );
    }
}
