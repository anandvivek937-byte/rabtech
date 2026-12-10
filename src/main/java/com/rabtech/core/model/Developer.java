package com.rabtech.core.model;
import java.math.BigDecimal;

import com.rabtech.core.exception.InvalidEmployeeDataException;
public final class Developer extends Employee {
    private final String primarySkill;
    public Developer(String id, String name, BigDecimal salary, String primarySkill) {
        super(id, name, salary);
        if (primarySkill == null || primarySkill.isBlank()) throw new InvalidEmployeeDataException("Primary skill is required");
        this.primarySkill = primarySkill.trim();
    }
    public String getPrimarySkill() { return primarySkill; }
    @Override public String getRole() { return "Developer"; }
    @Override public BigDecimal calculateAnnualBonus() { return getMonthlySalary().multiply(BigDecimal.valueOf(12)).multiply(new BigDecimal("0.10")); }
}