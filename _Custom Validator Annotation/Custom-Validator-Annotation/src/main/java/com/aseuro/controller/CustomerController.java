package com.aseuro.controller;

import com.aseuro.payload.CustomerRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @PostMapping
    public ResponseEntity<Object> createCustomer(@Valid @RequestBody CustomerRequest request, BindingResult bindingResult) {

        // 🔥 Handle validation errors manually
        if (bindingResult.hasErrors()) {
            Map<String, Object> response = new LinkedHashMap<>();
            response.put("timestamp", new Date());
            response.put("status", HttpStatus.BAD_REQUEST.value());

            Map<String, String> fieldErrors = new LinkedHashMap<>();
            for (FieldError error : bindingResult.getFieldErrors()) {
                fieldErrors.put(error.getField(), error.getDefaultMessage());
            }

            response.put("errors", fieldErrors);
            return ResponseEntity.badRequest().body(response);
        }

        // ✅ If valid input
        return ResponseEntity.ok("Customer created successfully with phone: " + request.getPhoneNumber());
    }
}
