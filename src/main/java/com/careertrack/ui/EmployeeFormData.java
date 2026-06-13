package com.careertrack.ui;

import com.careertrack.model.EmployeeStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeFormData(
        String fullName,
        String email,
        String department,
        String role,
        String location,
        BigDecimal salary,
        LocalDate startDate,
        EmployeeStatus status
) {
}

