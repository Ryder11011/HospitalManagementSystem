package Doctor;

import txtFileEditor.UserTxt;
import java.awt.event.KeyAdapter;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class HistoryPanel {
    private static final String APPT_FILE = "Appointment.txt";
    private static final String CUSTOMER_FILE = "Customer.txt";
    private static final String DOCTOR_FILE = "Doctor.txt";

    private String doctorEmail;
    private JTextField searchField;
    private DefaultTableModel model;

    public HistoryPanel(String doctorEmail) {
        this.doctorEmail = doctorEmail;
    }

    // To get the JPanel containing the JTable and other UI components
    public JPanel getPanel(int width, int height) {
        JPanel panel = new JPanel();
        panel.setSize(width, height);
        panel.setLayout(new BorderLayout());

        // Create search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search by Patient Name or Appointment ID:"));
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");

        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        // Create table
        String[] colNames = {"ID", "Patient", "Date", "Time", "Doctor", "Feedback", "Charge"};
        model = new DefaultTableModel(colNames, 0);

        // Load all completed appointments initially
        loadCompletedAppointments(model, "");

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Add search functionality
        searchButton.addActionListener(e -> {
            String searchTerm = searchField.getText().trim();
            loadCompletedAppointments(model, searchTerm);
        });

        clearButton.addActionListener(e -> {
            searchField.setText("");
            loadCompletedAppointments(model, "");
        });

        // Add real-time search as user types
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                String searchTerm = searchField.getText().trim();
                loadCompletedAppointments(model, searchTerm);
            }
        });

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // Load completed appointments with search functionality
    private void loadCompletedAppointments(DefaultTableModel model, String searchTerm) {
        model.setRowCount(0);
        List<Object[]> rows = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(APPT_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",", -1); // Keep trailing empty fields

                // Ensure we have all 8 fields (extend array if needed)
                if (data.length < 8) {
                    String[] extended = new String[8];
                    System.arraycopy(data, 0, extended, 0, data.length);
                    // Fill missing fields with empty strings
                    for (int i = data.length; i < 8; i++) {
                        extended[i] = "";
                    }
                    data = extended;
                }

                // Check if appointment belongs to current doctor
                if (data.length > 5 && data[5].trim().equals(doctorEmail)) {

                    // ONLY show appointments where feedback OR charges have been filled
                    String feedback = (data[6] != null) ? data[6].trim() : "";
                    String charges = (data[7] != null) ? data[7].trim() : "";

                    // Show in HistoryPanel ONLY if feedback OR charges are NOT empty
                    if (!feedback.isEmpty() || !charges.isEmpty()) {
                        String customerName = getCustomerName(data[1].trim());
                        String doctorName = getDoctorName(data[5].trim());

                        // Apply search filter
                        if (searchTerm.isEmpty() ||
                                customerName.toLowerCase().contains(searchTerm.toLowerCase()) ||
                                data[0].trim().contains(searchTerm)) {

                            rows.add(new Object[]{
                                    data[0].trim(), // ID
                                    customerName, // Customer name
                                    data[2].trim(), // Date
                                    data[3].trim(), // Time
                                    doctorName, // Doctor name
                                    feedback.isEmpty() ? "No Feedback" : feedback, // Feedback
                                    charges.isEmpty() ? "No Charge" : charges      // Charge
                            });
                        }
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Error loading completed appointments: " + e.getMessage());
        }

        for (Object[] row : rows) {
            model.addRow(row);
        }
    }

    // Helper method to get customer name from email
    private String getCustomerName(String customerEmail) {
        try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 2 && data[1].equals(customerEmail)) {
                    return data[0]; // Return customer name
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading customer file: " + e.getMessage());
        }
        return customerEmail; // Return email if name not found
    }

    // Helper method to get doctor name from email
    private String getDoctorName(String doctorEmail) {
        try (BufferedReader reader = new BufferedReader(new FileReader(DOCTOR_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 2 && data[1].equals(doctorEmail)) {
                    return data[0]; // Return doctor name
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading doctor file: " + e.getMessage());
        }
        return doctorEmail; // Return email if name not found
    }
}
