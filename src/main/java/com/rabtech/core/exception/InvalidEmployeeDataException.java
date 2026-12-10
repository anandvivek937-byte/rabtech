package com.rabtech.core.exception;
/** Unchecked exception for invalid business input. */
public class InvalidEmployeeDataException extends RuntimeException {
    public InvalidEmployeeDataException(String message) { super(message); }
}