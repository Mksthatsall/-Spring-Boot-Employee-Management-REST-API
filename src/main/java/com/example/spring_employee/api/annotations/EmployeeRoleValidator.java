package com.example.spring_employee.api.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class EmployeeRoleValidator implements ConstraintValidator<EmployeeRoleValidation, String> {
    @Override
    public boolean isValid(String inputRole, ConstraintValidatorContext constraintValidatorContext) {
        if (inputRole == null) return false;
        String normalized = inputRole.trim().toUpperCase();
        List<String> roles = List.of("ADMIN", "EMPLOYEE");
        return roles.contains(normalized);
    }
}
