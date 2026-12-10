package com.rabtech.core.exception;
/** Checked exception for missing employee lookup. */
public class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String id) { super("Employee not found: " + id); }
}