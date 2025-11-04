package com.aseuro.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class PhoneNumberValidator implements ConstraintValidator<ValidPhoneNumber, String> {

    // ✅ Correctly concatenated regex with OR conditions
    private static final String PHONE_REGEX =
            "^(\\+1-\\d{3}-\\d{3}-\\d{4})$" +
                    "|^(\\+44-\\d{4}-\\d{6})$" +
                    "|^(\\+91-\\d{10})$";

    private static final Pattern pattern = Pattern.compile(PHONE_REGEX);

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return false;
        }
        return pattern.matcher(value).matches();
    }
}
