package com.rabtech.core.model;

import com.rabtech.core.exception.InvalidEmployeeDataException;
import java.math.BigDecimal;
import java.util.Objects;

/** Base class demonstrating encapsulation and inheritance. */
public abstract class Employee {
    private final String id;
    private String name;
    private BigDecimal monthlySalary;

    protected Employee(String id, String name, BigDecimal monthlySalary) {
        if (id == null || id.isBlank()) throw new InvalidEmployeeDataException("Employee id is required");
        setName(name);
        setMonthlySalary(monthlySalary);
        this.id = id;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public BigDecimal getMonthlySalary() { return monthlySalary; }
    public final void setName(String name) {
        if (name == null || name.isBlank()) throw new InvalidEmployeeDataException("Employee name is required");
        this.name = name.trim();
    }
    public final void setMonthlySalary(BigDecimal salary) {
        if (salary == null || salary.signum() < 0) throw new InvalidEmployeeDataException("Salary cannot be negative or null");
        this.monthlySalary = salary;
    }
    public abstract String getRole();
    public abstract BigDecimal calculateAnnualBonus();
    @Override public boolean equals(Object other) { return other instanceof Employee e && id.equals(e.id); }
    @Override public int hashCode() { return Objects.hash(id); }
    @Override public String toString() { return getRole()+"["+id+", "+name+"]"; }
}