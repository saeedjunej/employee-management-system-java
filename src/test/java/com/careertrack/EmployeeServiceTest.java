package com.careertrack;

import com.careertrack.model.Employee;
import com.careertrack.model.EmployeeStatus;
import com.careertrack.repository.EmployeeRepository;
import com.careertrack.service.EmployeeService;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;

public class EmployeeServiceTest {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService(new EmployeeRepository(Path.of("data", "test-employees.csv")));

        Employee employee = service.addEmployee(
                "Test User",
                "test@example.com",
                "Engineering",
                "Java Developer",
                "Berlin",
                new BigDecimal("50000"),
                LocalDate.of(2026, 1, 10),
                EmployeeStatus.ACTIVE
        );

        assertTrue(employee.getId() > 0, "Employee ID should be positive");
        assertTrue(service.search("Berlin", null).size() > 0, "Search should find Berlin employee");
        assertTrue(service.updateEmployee(employee.getId(), "Test User", "test@example.com", "Engineering",
                "Java Developer", "Berlin", new BigDecimal("52000"), LocalDate.of(2026, 1, 10), EmployeeStatus.PROBATION),
                "Update should succeed");
        assertTrue(service.deleteEmployee(employee.getId()), "Delete should succeed");

        System.out.println("All tests passed.");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}

