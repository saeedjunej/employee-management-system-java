package com.careertrack.ui;

import com.careertrack.model.Employee;
import com.careertrack.model.EmployeeStatus;
import com.careertrack.service.EmployeeService;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

public class MainFrame extends JFrame {
    private final EmployeeService service;
    private final EmployeeTableModel tableModel = new EmployeeTableModel();
    private final JTable table = new JTable(tableModel);
    private final JTextField searchField = new JTextField(24);
    private final JComboBox<String> statusFilter = new JComboBox<>(new String[]{"ALL", "ACTIVE", "PROBATION", "ON_LEAVE", "INACTIVE"});
    private final JLabel totalLabel = new JLabel();
    private final JLabel activeLabel = new JLabel();
    private final JLabel probationLabel = new JLabel();
    private final JLabel salaryLabel = new JLabel();

    public MainFrame(EmployeeService service) {
        this.service = service;

        setTitle("CareerTrack Employee Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1180, 720);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);

        refresh();
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        JLabel title = new JLabel("CareerTrack");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));

        JLabel subtitle = new JLabel("Employee Management System");
        subtitle.setForeground(new Color(203, 213, 225));
        subtitle.setHorizontalAlignment(SwingConstants.RIGHT);

        header.add(title, BorderLayout.WEST);
        header.add(subtitle, BorderLayout.EAST);
        return header;
    }

    private JPanel createMainPanel() {
        JPanel container = new JPanel(new BorderLayout(0, 14));
        container.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        container.setBackground(new Color(248, 250, 252));

        container.add(createDashboard(), BorderLayout.NORTH);
        container.add(createTablePanel(), BorderLayout.CENTER);
        return container;
    }

    private JPanel createDashboard() {
        JPanel dashboard = new JPanel(new GridLayout(1, 4, 14, 0));
        dashboard.setOpaque(false);

        dashboard.add(card("Total Employees", totalLabel));
        dashboard.add(card("Active", activeLabel));
        dashboard.add(card("Probation", probationLabel));
        dashboard.add(card("Average Salary", salaryLabel));
        return dashboard;
    }

    private JPanel card(String title, JLabel valueLabel) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(new Color(71, 85, 105));
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        valueLabel.setForeground(new Color(15, 23, 42));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);
        panel.add(createToolbar(), BorderLayout.NORTH);

        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createToolbar() {
        JPanel toolbar = new JPanel(new BorderLayout());
        toolbar.setOpaque(false);

        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filters.setOpaque(false);
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        searchButton.addActionListener(event -> refresh());
        clearButton.addActionListener(event -> {
            searchField.setText("");
            statusFilter.setSelectedItem("ALL");
            refresh();
        });

        filters.add(new JLabel("Search"));
        filters.add(searchField);
        filters.add(new JLabel("Status"));
        filters.add(statusFilter);
        filters.add(searchButton);
        filters.add(clearButton);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);
        JButton addButton = new JButton("Add Employee");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");

        addButton.addActionListener(event -> addEmployee());
        editButton.addActionListener(event -> editEmployee());
        deleteButton.addActionListener(event -> deleteEmployee());

        actions.add(addButton);
        actions.add(editButton);
        actions.add(deleteButton);

        toolbar.add(filters, BorderLayout.WEST);
        toolbar.add(actions, BorderLayout.EAST);
        return toolbar;
    }

    private void addEmployee() {
        EmployeeDialog dialog = new EmployeeDialog(this, null);
        dialog.setVisible(true);

        if (dialog.isSaved()) {
            try {
                EmployeeFormData data = dialog.getFormData();
                service.addEmployee(data.fullName(), data.email(), data.department(), data.role(), data.location(),
                        data.salary(), data.startDate(), data.status());
                refresh();
            } catch (IllegalArgumentException exception) {
                showError(exception.getMessage());
            }
        }
    }

    private void editEmployee() {
        Employee selected = getSelectedEmployee();
        if (selected == null) {
            showError("Please select an employee first.");
            return;
        }

        EmployeeDialog dialog = new EmployeeDialog(this, selected);
        dialog.setVisible(true);

        if (dialog.isSaved()) {
            try {
                EmployeeFormData data = dialog.getFormData();
                service.updateEmployee(selected.getId(), data.fullName(), data.email(), data.department(), data.role(),
                        data.location(), data.salary(), data.startDate(), data.status());
                refresh();
            } catch (IllegalArgumentException exception) {
                showError(exception.getMessage());
            }
        }
    }

    private void deleteEmployee() {
        Employee selected = getSelectedEmployee();
        if (selected == null) {
            showError("Please select an employee first.");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(this, "Delete selected employee?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirmation == JOptionPane.YES_OPTION) {
            service.deleteEmployee(selected.getId());
            refresh();
        }
    }

    private Employee getSelectedEmployee() {
        int row = table.getSelectedRow();
        if (row < 0) {
            return null;
        }

        return tableModel.getEmployeeAt(table.convertRowIndexToModel(row));
    }

    private void refresh() {
        EmployeeStatus selectedStatus = getSelectedStatus();
        tableModel.setEmployees(service.search(searchField.getText(), selectedStatus));
        totalLabel.setText(String.valueOf(service.getAllEmployees().size()));
        activeLabel.setText(String.valueOf(service.countByStatus(EmployeeStatus.ACTIVE)));
        probationLabel.setText(String.valueOf(service.countByStatus(EmployeeStatus.PROBATION)));
        salaryLabel.setText("EUR " + service.averageSalary());
    }

    private EmployeeStatus getSelectedStatus() {
        String selected = (String) statusFilter.getSelectedItem();
        if (selected == null || selected.equals("ALL")) {
            return null;
        }

        return EmployeeStatus.valueOf(selected);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }
}

