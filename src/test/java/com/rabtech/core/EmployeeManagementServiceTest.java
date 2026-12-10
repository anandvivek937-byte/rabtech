package com.rabtech.core;

import com.rabtech.core.exception.*;
import com.rabtech.core.model.*;
import com.rabtech.core.service.EmployeeManagementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeManagementServiceTest {
    private EmployeeManagementService service;
    @BeforeEach void setUp() throws Exception {
        service = new EmployeeManagementService();
        service.addEmployee(new Manager("M-01", "Asha", new BigDecimal("80000"), 5));
        service.addEmployee(new Developer("D-01", "Rahul", new BigDecimal("60000"), "Java"));
        service.addEmployee(new Developer("D-02", "Neha", new BigDecimal("70000"), "React"));
    }
    @Test void supportsInheritanceAndPolymorphicBonus() {
        assertEquals("Manager", service.getAllEmployees().get(0).getRole());
        assertEquals(new BigDecimal("144000.00"), service.getAllEmployees().get(0).calculateAnnualBonus());
        assertEquals(new BigDecimal("72000.00"), service.getAllEmployees().get(1).calculateAnnualBonus());
    }
    @Test void rejectsDuplicateIdsWithCheckedException() {
        assertThrows(EmployeeAlreadyExistsException.class, () -> service.addEmployee(new Developer("D-01", "Other", new BigDecimal("1"), "Java")));
    }
    @Test void lookupMissingEmployeeUsesCheckedException() {
        assertThrows(EmployeeNotFoundException.class, () -> service.findById("missing"));
    }
    @Test void filtersAndSortsUsingStreams() {
        List<Employee> result = service.findWithSalaryAtLeast(new BigDecimal("65000"));
        assertEquals(List.of("Asha", "Neha"), result.stream().map(Employee::getName).toList());
    }
    @Test void groupsByRoleAndCalculatesPayroll() {
        assertEquals(2, service.groupByRole().get("Developer").size());
        assertEquals(new BigDecimal("210000"), service.totalMonthlyPayroll());
    }
    @Test void recordProvidesImmutableDepartmentValue() {
        Department department = new Department(" eng ", "Engineering");
        assertEquals("ENG", department.code());
        assertEquals("Engineering", department.name());
    }
    @Test void validatesInvalidBusinessDataWithUncheckedException() {
        assertThrows(InvalidEmployeeDataException.class, () -> new Developer("D-03", "Bad", new BigDecimal("-1"), "Java"));
        assertThrows(InvalidEmployeeDataException.class, () -> new Manager("M-02", "Bad", BigDecimal.TEN, -1));
    }
    @Test void removeUpdatesListSetAndMapTogether() throws Exception {
        assertTrue(service.removeEmployee("D-01"));
        assertEquals(2, service.count());
        assertThrows(EmployeeNotFoundException.class, () -> service.findById("D-01"));
        assertFalse(service.removeEmployee("D-01"));
    }
}
