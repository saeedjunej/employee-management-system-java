package com.careertrack.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Employee {
    private final int id;
    private String fullName;
    private String email;
    private String department;
    private String role;
    private String location;
    private BigDecimal salary;
    private LocalDate startDate;
    private EmployeeStatus status;

    public Employee(int id, String fullName, String email, String department, String role, String location,
                    BigDecimal salary, LocalDate startDate, EmployeeStatus status) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.department = department;
        this.role = role;
        this.location = location;
        this.salary = salary;
        this.startDate = startDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public void setStatus(EmployeeStatus status) {
        this.status = status;
    }
}

