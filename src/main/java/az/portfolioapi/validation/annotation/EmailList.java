package az.portfolioapi.validation.annotation;

import az.portfolioapi.validation.validator.EmailListValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = EmailListValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface EmailList {

    String message() default "One or more emails are invalid";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}


