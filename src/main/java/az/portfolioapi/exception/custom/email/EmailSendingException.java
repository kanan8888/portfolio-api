package az.portfolioapi.exception.custom.email;

import az.portfolioapi.exception.custom.common.BaseException;
import org.springframework.http.HttpStatus;

import java.util.List;

public class EmailSendingException extends BaseException {

    public EmailSendingException(List<String> failedRecipients) {
        super(
                "error.email.sending.failed",
                String.format("Failed to send email to the following recipients: %s", String.join(", ", failedRecipients)),
                HttpStatus.INTERNAL_SERVER_ERROR,
                new Object[] { String.join(", ", failedRecipients) }
        );
    }
}
