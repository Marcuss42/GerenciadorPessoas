package PessoaApp.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = NoNumbersValidator.class)
@Target({ ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface NoNumbers {
    String message() default "deve conter apenas letras.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
