package Doctor;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import txtFileEditor.*;

public class ChargesFeedback implements AppointmentEditor {
    private static final String USERS_FILE = "Users.txt";
    private static final String APPT_FILE = "Appointment.txt";

    private final String doctorEmail;

    public ChargesFeedback(String doctorEmail) {
        this.doctorEmail = doctorEmail;
    }

    private String getCustomerName(String email) {
        UserTxt user = new UserTxt(email);
        String name = user.getName();
        return name.equals("No Name Found") ? email : name;
    }

    private String getDoctorName(String email) {
        UserTxt user = new UserTxt(email);
        String name = user.getName();
        return name.equals("No Name Found") ? email : name;
    }

    public JPanel getPanel(int width, int height) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setVisible(true);
        panel.setPreferredSize(new Dimension(width, height));

        String[] colNames = {"Appointment_ID", "Customer Name", "Date", "Time", "Doctor", "Feedback", "Charge"};
        DefaultTableModel model = new DefaultTableModel(colNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Input area
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField feedbackField = new JTextField(24);
        JTextField chargeField = new JTextField(10);
        JButton updateBtn = new JButton("Update");
        JButton refreshBtn = new JButton("Reload");

        inputPanel.add(new JLabel("Feedback:"));
        inputPanel.add(feedbackField);
        inputPanel.add(new JLabel("Charge:"));
        inputPanel.add(chargeField);
        inputPanel.add(updateBtn);
        inputPanel.add(refreshBtn);

        panel.add(inputPanel, BorderLayout.SOUTH);

        // When a row is selected, populate inputs
        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    feedbackField.setText(String.valueOf(table.getValueAt(row, 5)));
                    chargeField.setText(String.valueOf(table.getValueAt(row, 6)));
                }
            }
        });

        // Load data initially
        loadAppointments(model);

        refreshBtn.addActionListener(ae -> loadAppointments(model));

        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(panel, "Select an appointment first.", "No selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String appointmentID = String.valueOf(table.getValueAt(row, 0));
            String feedback = feedbackField.getText().trim();
            String chargeStr = chargeField.getText().trim();

            // Validate charge
            if (!chargeStr.isEmpty()) {
                try {
                    double amount = Double.parseDouble(chargeStr);
                    if (amount < 0) throw new NumberFormatException();
                } catch (NumberFormatException nfe) {
                    JOptionPane.showMessageDialog(panel, "Charge must be a non-negative number (e.g., 0, 50, 75.50).",
                            "Invalid charge", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Do the file update on a background thread
            new Thread(() -> {
                updateAppointment(feedback, chargeStr, appointmentID);
                boolean ok = true; // Assume success for now, or modify interface to return boolean

                SwingUtilities.invokeLater(() -> {
                    if (ok) {
                        // Update the selected row in the model to reflect changes immediately
                        model.setValueAt(feedback, row, 5);
                        model.setValueAt(chargeStr, row, 6);
                        JOptionPane.showMessageDialog(panel, "Charges/Feedback updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(panel, "Failed to update the appointment file.",
                                "Update error", JOptionPane.ERROR_MESSAGE);
                    }
                });
            }).start();
        });

        return panel;
    }
  // Load appointments without feedback and charges
  private void loadAppointments(DefaultTableModel model) {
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

                  // ONLY show appointments where BOTH feedback AND charges are null
                  String feedback =data[6];
                  String charges = data[7] ;

                  // Show in ChargesFeedback panel ONLY if both are empty/null
                  if (feedback.equalsIgnoreCase("null") && charges.equalsIgnoreCase("null")) {
                      rows.add(new Object[]{
                              data[0].trim(), // ID
                              getCustomerName(data[1].trim()), // Customer name
                              data[2].trim(), // Date
                              data[3].trim(), // Time
                              getDoctorName(data[5].trim()), // Doctor name
                              feedback, // Feedback placeholder
                              charges       // Charge placeholder
                      });
                  }
              }
          }

      } catch (IOException e) {
          System.err.println("Error loading appointments: " + e.getMessage());
      }

      for (Object[] row : rows) {
          model.addRow(row);
      }
  }


}