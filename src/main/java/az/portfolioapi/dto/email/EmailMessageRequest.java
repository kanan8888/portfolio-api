package az.portfolioapi.dto.email;

import az.portfolioapi.validation.annotation.EmailList;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import lombok.experimental.FieldNameConstants;

import java.util.List;

@Data
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@FieldNameConstants
public class EmailMessageRequest {

    @NotEmpty(message = "{validation.email.recipients.not.empty}")
    @EmailList(message = "{validation.email.recipients.invalid}")
    List<String> to;

    @NotBlank(message = "{validation.email.subject.not.blank}")
    @Size(max = 200, message = "{validation.email.subject.size}")
    String subject;

    @NotBlank(message = "{validation.email.body.not.blank}")
    String body;

    boolean html;
}

/*
        //List<@Email(message = "{validation.user.email.email}") String> to;
 */
