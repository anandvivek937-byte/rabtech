package com.rabtech.core.model;

import com.rabtech.core.exception.InvalidEmployeeDataException;
/** Java record: immutable value object. */
public record Department(String code, String name) {
    public Department {
        if (code == null || code.isBlank()) throw new InvalidEmployeeDataException("Department code is required");
        if (name == null || name.isBlank()) throw new InvalidEmployeeDataException("Department name is required");
        code = code.trim().toUpperCase(); name = name.trim();
    }
}