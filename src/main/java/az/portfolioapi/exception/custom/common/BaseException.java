package az.portfolioapi.exception.custom.common;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class BaseException extends RuntimeException {

    private final String messageKey;
    private final HttpStatus httpStatus;
    private final Object[] args;

    public BaseException(String messageKey, String logMessage, HttpStatus httpStatus, Object[] args) {
        super(logMessage);
        this.messageKey = messageKey;
        this.httpStatus = httpStatus;
        this.args = args;
        //this.args = args != null ? args : new Object[0];
    }
}