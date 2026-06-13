package com.careertrack.ui;

import com.careertrack.model.Employee;
import com.careertrack.model.EmployeeStatus;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.time.LocalDate;

public class EmployeeDialog extends JDialog {
    private final JTextField nameField = new JTextField(24);
    private final JTextField emailField = new JTextField(24);
    private final JTextField departmentField = new JTextField(24);
    private final JTextField roleField = new JTextField(24);
    private final JTextField locationField = new JTextField(24);
    private final JTextField salaryField = new JTextField(24);
    private final JTextField startDateField = new JTextField(24);
    private final JComboBox<EmployeeStatus> statusBox = new JComboBox<>(EmployeeStatus.values());
    private boolean saved;

    public EmployeeDialog(MainFrame owner, Employee employee) {
        super(owner, employee == null ? "Add Employee" : "Edit Employee", true);
        setSize(430, 460);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        add(createFormPanel(), BorderLayout.CENTER);
        add(createActionPanel(), BorderLayout.SOUTH);

        if (employee != null) {
            fillForm(employee);
        } else {
            startDateField.setText(LocalDate.now().toString());
            statusBox.setSelectedItem(EmployeeStatus.ACTIVE);
        }
    }

    public boolean isSaved() {
        return saved;
    }

    public EmployeeFormData getFormData() {
        return new EmployeeFormData(
                nameField.getText(),
                emailField.getText(),
                departmentField.getText(),
                roleField.getText(),
                locationField.getText(),
                new BigDecimal(salaryField.getText().trim()),
                LocalDate.parse(startDateField.getText().trim()),
                (EmployeeStatus) statusBox.getSelectedItem()
        );
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 10, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 5, 7, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addRow(panel, gbc, 0, "Full name", nameField);
        addRow(panel, gbc, 1, "Email", emailField);
        addRow(panel, gbc, 2, "Department", departmentField);
        addRow(panel, gbc, 3, "Role", roleField);
        addRow(panel, gbc, 4, "Location", locationField);
        addRow(panel, gbc, 5, "Salary", salaryField);
        addRow(panel, gbc, 6, "Start date", startDateField);
        addRow(panel, gbc, 7, "Status", statusBox);

        return panel;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel();
        javax.swing.JButton saveButton = new javax.swing.JButton("Save");
        javax.swing.JButton cancelButton = new javax.swing.JButton("Cancel");

        saveButton.addActionListener(event -> {
            try {
                getFormData();
                saved = true;
                dispose();
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(this, "Please check salary and date. Date format: yyyy-mm-dd");
            }
        });

        cancelButton.addActionListener(event -> dispose());

        panel.add(saveButton);
        panel.add(cancelButton);
        return panel;
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, java.awt.Component field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(field, gbc);
    }

    private void fillForm(Employee employee) {
        nameField.setText(employee.getFullName());
        emailField.setText(employee.getEmail());
        departmentField.setText(employee.getDepartment());
        roleField.setText(employee.getRole());
        locationField.setText(employee.getLocation());
        salaryField.setText(employee.getSalary().toPlainString());
        startDateField.setText(employee.getStartDate().toString());
        statusBox.setSelectedItem(employee.getStatus());
    }
}

