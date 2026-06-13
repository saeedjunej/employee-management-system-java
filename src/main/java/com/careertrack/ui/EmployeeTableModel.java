package com.careertrack.ui;

import com.careertrack.model.Employee;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class EmployeeTableModel extends AbstractTableModel {
    private final String[] columns = {"ID", "Name", "Email", "Department", "Role", "Location", "Salary", "Start Date", "Status"};
    private List<Employee> employees = new ArrayList<>();

    public void setEmployees(List<Employee> employees) {
        this.employees = new ArrayList<>(employees);
        fireTableDataChanged();
    }

    public Employee getEmployeeAt(int rowIndex) {
        return employees.get(rowIndex);
    }

    @Override
    public int getRowCount() {
        return employees.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Employee employee = employees.get(rowIndex);

        return switch (columnIndex) {
            case 0 -> employee.getId();
            case 1 -> employee.getFullName();
            case 2 -> employee.getEmail();
            case 3 -> employee.getDepartment();
            case 4 -> employee.getRole();
            case 5 -> employee.getLocation();
            case 6 -> employee.getSalary();
            case 7 -> employee.getStartDate();
            case 8 -> employee.getStatus();
            default -> "";
        };
    }
}

