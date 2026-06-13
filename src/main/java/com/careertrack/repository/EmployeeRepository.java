package com.careertrack.repository;

import com.careertrack.model.Employee;
import com.careertrack.model.EmployeeStatus;
import com.careertrack.util.CsvUtil;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {
    private final Path filePath;

    public EmployeeRepository(Path filePath) {
        this.filePath = filePath;
    }

    public List<Employee> load() {
        if (!Files.exists(filePath)) {
            return sampleEmployees();
        }

        try {
            List<Employee> employees = new ArrayList<>();
            List<String> lines = Files.readAllLines(filePath);

            for (String line : lines) {
                if (line.isBlank()) {
                    continue;
                }

                List<String> columns = CsvUtil.parseLine(line);
                if (columns.size() != 9) {
                    continue;
                }

                employees.add(new Employee(
                        Integer.parseInt(columns.get(0)),
                        columns.get(1),
                        columns.get(2),
                        columns.get(3),
                        columns.get(4),
                        columns.get(5),
                        new BigDecimal(columns.get(6)),
                        LocalDate.parse(columns.get(7)),
                        EmployeeStatus.valueOf(columns.get(8))
                ));
            }

            return employees;
        } catch (IOException exception) {
            throw new IllegalStateException("Could not load employee data.", exception);
        }
    }

    public void save(List<Employee> employees) {
        try {
            Files.createDirectories(filePath.getParent());

            List<String> lines = new ArrayList<>();
            for (Employee employee : employees) {
                lines.add(CsvUtil.toLine(List.of(
                        String.valueOf(employee.getId()),
                        employee.getFullName(),
                        employee.getEmail(),
                        employee.getDepartment(),
                        employee.getRole(),
                        employee.getLocation(),
                        employee.getSalary().toPlainString(),
                        employee.getStartDate().toString(),
                        employee.getStatus().name()
                )));
            }

            Files.write(filePath, lines);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not save employee data.", exception);
        }
    }

    private List<Employee> sampleEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Amina Khan", "amina.khan@example.com", "Engineering", "Junior Java Developer", "Berlin",
                new BigDecimal("48000"), LocalDate.of(2025, 3, 1), EmployeeStatus.ACTIVE));
        employees.add(new Employee(2, "Jonas Weber", "jonas.weber@example.com", "Product", "Product Assistant", "Munich",
                new BigDecimal("43000"), LocalDate.of(2024, 11, 15), EmployeeStatus.PROBATION));
        employees.add(new Employee(3, "Sara Ahmed", "sara.ahmed@example.com", "HR", "Recruiting Coordinator", "Hamburg",
                new BigDecimal("41000"), LocalDate.of(2023, 8, 7), EmployeeStatus.ON_LEAVE));
        return employees;
    }
}

