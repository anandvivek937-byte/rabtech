package com.rabtech.core.model;
import java.math.BigDecimal;

import com.rabtech.core.exception.InvalidEmployeeDataException;
public final class Manager extends Employee {
    private final int teamSize;
    public Manager(String id, String name, BigDecimal salary, int teamSize) {
        super(id, name, salary);
        if (teamSize < 0) throw new InvalidEmployeeDataException("Team size cannot be negative");
        this.teamSize = teamSize;
    }
    public int getTeamSize() { return teamSize; }
    @Override public String getRole() { return "Manager"; }
    @Override public BigDecimal calculateAnnualBonus() { return getMonthlySalary().multiply(BigDecimal.valueOf(12)).multiply(new BigDecimal("0.15")); }
}