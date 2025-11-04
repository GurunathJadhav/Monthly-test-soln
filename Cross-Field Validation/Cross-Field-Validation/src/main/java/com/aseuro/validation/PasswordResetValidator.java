package com.aseuro.validation;

import com.aseuro.payload.PasswordResetRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class PasswordResetValidator implements ConstraintValidator<ValidPasswordReset, PasswordResetRequest> {

    private static final Pattern STRONG_PASSWORD_PATTERN = Pattern.compile(
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$"
    );

    @Override
    public boolean isValid(PasswordResetRequest request, ConstraintValidatorContext context) {
        if (request == null) return true; // let @NotNull handle null objects

        boolean valid = true;

        // Disable default constraint violation message
        context.disableDefaultConstraintViolation();

        // ✅ 1. Check password strength
        if (request.getPassword() == null || !STRONG_PASSWORD_PATTERN.matcher(request.getPassword()).matches()) {
            context.buildConstraintViolationWithTemplate(
                    "Password must be at least 8 characters long, include uppercase, lowercase, digit, and special character."
            ).addPropertyNode("password").addConstraintViolation();
            valid = false;
        }

        // ✅ 2. Check password and confirmPassword match
        if (request.getPassword() != null && request.getConfirmPassword() != null &&
                !request.getPassword().equals(request.getConfirmPassword())) {
            context.buildConstraintViolationWithTemplate(
                    "Password and Confirm Password must match."
            ).addPropertyNode("confirmPassword").addConstraintViolation();
            valid = false;
        }

        // ✅ 3. Check new password is not same as old password
        if (request.getOldPassword() != null && request.getPassword() != null &&
                request.getOldPassword().equals(request.getPassword())) {
            context.buildConstraintViolationWithTemplate(
                    "New password must be different from old password."
            ).addPropertyNode("password").addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}
