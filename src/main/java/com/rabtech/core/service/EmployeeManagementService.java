package com.rabtech.core.service;

import com.rabtech.core.exception.InvalidEmployeeDataException;
import com.rabtech.core.model.*;
import com.rabtech.core.exception.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/** In-memory business engine demonstrating List, Set, Map, generics, Streams and Lambdas. */
public class EmployeeManagementService {
    private final List<Employee> employees = new ArrayList<>();
    private final Set<String> employeeIds = new HashSet<>();
    private final Map<String, Employee> employeeById = new HashMap<>();

    public void addEmployee(Employee employee) throws EmployeeAlreadyExistsException {
        if (employee == null) throw new InvalidEmployeeDataException("Employee cannot be null");
        if (!employeeIds.add(employee.getId())) throw new EmployeeAlreadyExistsException(employee.getId());
        employees.add(employee);
        employeeById.put(employee.getId(), employee);
    }
    public Employee findById(String id) throws EmployeeNotFoundException {
        Employee employee = employeeById.get(id);
        if (employee == null) throw new EmployeeNotFoundException(id);
        return employee;
    }
    public List<Employee> getAllEmployees() { return List.copyOf(employees); }
    public List<Employee> findByRole(String role) {
        return employees.stream().filter(e -> e.getRole().equalsIgnoreCase(role)).toList();
    }
    public List<Employee> findWithSalaryAtLeast(BigDecimal minimum) {
        Objects.requireNonNull(minimum, "Minimum salary is required");
        return employees.stream().filter(e -> e.getMonthlySalary().compareTo(minimum) >= 0)
                .sorted(Comparator.comparing(Employee::getMonthlySalary).reversed()).toList();
    }
    public List<EmployeeSummary> summariesSortedByName() {
        return employees.stream().sorted(Comparator.comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER))
                .map(e -> new EmployeeSummary(e.getId(), e.getName(), e.getRole(), e.getMonthlySalary())).toList();
    }
    public Map<String, List<Employee>> groupByRole() {
        return employees.stream().collect(Collectors.groupingBy(Employee::getRole));
    }
    public BigDecimal totalMonthlyPayroll() {
        return employees.stream().map(Employee::getMonthlySalary).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    public boolean removeEmployee(String id) {
        Employee removed = employeeById.remove(id);
        if (removed == null) return false;
        employeeIds.remove(id);
        employees.remove(removed);
        return true;
    }
    public int count() { return employees.size(); }
}