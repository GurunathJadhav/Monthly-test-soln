package com.aseuro.service;

import com.aseuro.exception.ResourceNotFoundException;
import jakarta.validation.ValidationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public String getUserById(Long id) {
        if (id == 1L) {
            return "User: John Doe";
        } else if (id == 2L) {
            throw new ValidationException("Invalid request data for user ID 2");
        } else if (id == 3L) {
            throw new DataIntegrityViolationException("Duplicate key violation for user ID 3");
        } else {
            throw new ResourceNotFoundException("User with ID " + id + " not found");
        }
    }
}
