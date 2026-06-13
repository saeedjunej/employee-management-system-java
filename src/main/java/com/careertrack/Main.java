package com.careertrack;

import com.careertrack.repository.EmployeeRepository;
import com.careertrack.service.EmployeeService;
import com.careertrack.ui.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // The default look and feel is acceptable if the system theme is unavailable.
            }

            EmployeeRepository repository = new EmployeeRepository(Path.of("data", "employees.csv"));
            EmployeeService service = new EmployeeService(repository);
            MainFrame frame = new MainFrame(service);
            frame.setVisible(true);
        });
    }
}

