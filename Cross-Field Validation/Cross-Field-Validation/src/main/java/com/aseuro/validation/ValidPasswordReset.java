package com.aseuro.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordResetValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPasswordReset {

    String message() default "Invalid password reset request";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
