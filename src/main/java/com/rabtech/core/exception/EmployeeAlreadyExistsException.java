package com.rabtech.core.exception;
/** Checked exception for duplicate employee registration. */
public class EmployeeAlreadyExistsException extends Exception {
    public EmployeeAlreadyExistsException(String id) { super("Employee already exists: " + id); }
}