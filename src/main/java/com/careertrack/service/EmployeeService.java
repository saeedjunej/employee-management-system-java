package com.careertrack.service;

import com.careertrack.model.Employee;
import com.careertrack.model.EmployeeStatus;
import com.careertrack.repository.EmployeeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class EmployeeService {
    private final EmployeeRepository repository;
    private final List<Employee> employees;
    private int nextId;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
        this.employees = new ArrayList<>(repository.load());
        this.nextId = employees.stream().map(Employee::getId).max(Comparator.naturalOrder()).orElse(0) + 1;
    }

    public Employee addEmployee(String fullName, String email, String department, String role, String location,
                                BigDecimal salary, LocalDate startDate, EmployeeStatus status) {
        validate(fullName, email, department, role, location, salary, startDate, status);

        Employee employee = new Employee(nextId++, fullName.trim(), email.trim(), department.trim(), role.trim(),
                location.trim(), salary, startDate, status);
        employees.add(employee);
        save();
        return employee;
    }

    public boolean updateEmployee(int id, String fullName, String email, String department, String role, String location,
                                  BigDecimal salary, LocalDate startDate, EmployeeStatus status) {
        validate(fullName, email, department, role, location, salary, startDate, status);

        Optional<Employee> employee = findById(id);
        if (employee.isEmpty()) {
            return false;
        }

        Employee existing = employee.get();
        existing.setFullName(fullName.trim());
        existing.setEmail(email.trim());
        existing.setDepartment(department.trim());
        existing.setRole(role.trim());
        existing.setLocation(location.trim());
        existing.setSalary(salary);
        existing.setStartDate(startDate);
        existing.setStatus(status);
        save();
        return true;
    }

    public boolean deleteEmployee(int id) {
        boolean removed = employees.removeIf(employee -> employee.getId() == id);
        if (removed) {
            save();
        }
        return removed;
    }

    public List<Employee> getAllEmployees() {
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getId))
                .toList();
    }

    public List<Employee> search(String query, EmployeeStatus status) {
        String normalized = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);

        return employees.stream()
                .filter(employee -> status == null || employee.getStatus() == status)
                .filter(employee -> normalized.isEmpty()
                        || employee.getFullName().toLowerCase(Locale.ROOT).contains(normalized)
                        || employee.getEmail().toLowerCase(Locale.ROOT).contains(normalized)
                        || employee.getDepartment().toLowerCase(Locale.ROOT).contains(normalized)
                        || employee.getRole().toLowerCase(Locale.ROOT).contains(normalized)
                        || employee.getLocation().toLowerCase(Locale.ROOT).contains(normalized))
                .sorted(Comparator.comparing(Employee::getId))
                .toList();
    }

    public long countByStatus(EmployeeStatus status) {
        return employees.stream().filter(employee -> employee.getStatus() == status).count();
    }

    public BigDecimal averageSalary() {
        if (employees.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal total = employees.stream()
                .map(Employee::getSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return total.divide(BigDecimal.valueOf(employees.size()), 0, java.math.RoundingMode.HALF_UP);
    }

    private Optional<Employee> findById(int id) {
        return employees.stream().filter(employee -> employee.getId() == id).findFirst();
    }

    private void save() {
        repository.save(employees);
    }

    private void validate(String fullName, String email, String department, String role, String location,
                          BigDecimal salary, LocalDate startDate, EmployeeStatus status) {
        requireText(fullName, "Full name");
        requireText(email, "Email");
        requireText(department, "Department");
        requireText(role, "Role");
        requireText(location, "Location");

        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email must contain @.");
        }

        if (salary == null || salary.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Salary must be greater than 0.");
        }

        if (startDate == null) {
            throw new IllegalArgumentException("Start date is required.");
        }

        if (status == null) {
            throw new IllegalArgumentException("Status is required.");
        }
    }

    private void requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " is required.");
        }
    }
}

