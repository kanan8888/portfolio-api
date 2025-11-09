package az.portfolioapi.validation.validator;

import az.portfolioapi.dto.email.EmailMessageRequest;
import az.portfolioapi.validation.annotation.EmailList;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.hibernate.validator.internal.constraintvalidators.bv.EmailValidator;
import java.util.List;

public class EmailListValidator implements ConstraintValidator<EmailList, List<String>> {

    private final EmailValidator validator = new EmailValidator();

    @Override
    public boolean isValid(List<String> value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return true;
        }

        boolean allValid = true;

        for (int i = 0; i < value.size(); i++) {
            String email = value.get(i);
            if (email == null || !validator.isValid(email, context)) {
                allValid = false;

                // Xətanı konkret elementə bağlamaq üçün... təkilləşdirmək lazım ola bilər....
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                        .addPropertyNode(EmailMessageRequest.Fields.to)
                        .inIterable().atIndex(i)
                        .addConstraintViolation();
            }
        }
        return allValid;
    }
}
