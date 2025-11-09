package az.portfolioapi.validation.annotation;

import az.portfolioapi.validation.validator.FieldMatchValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Constraint(validatedBy = FieldMatchValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Documented
public @interface FieldMatch {

    String first();
    String second();
    String message() default "Fields do not match";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
