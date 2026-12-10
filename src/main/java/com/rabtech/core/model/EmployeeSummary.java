package com.rabtech.core.model;
import java.math.BigDecimal;
/** Immutable projection record returned by the business engine. */
public record EmployeeSummary(String id, String name, String role, BigDecimal monthlySalary) {}