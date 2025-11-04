package com.aseuro.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PhoneNumberValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPhoneNumber {

    String message() default "Invalid phone number format. Expected formats: +1-234-567-8900 (US), +44-1234-567890 (UK), +91-9876543210 (IN)";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
