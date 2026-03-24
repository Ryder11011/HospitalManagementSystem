package Staff;

import txtFileEditor.UserTxt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class AssignDoctors {
    JPanel AssignDoctorsPanel = new JPanel();

    JTable topTable;        // Doctor Table
    JTable bottomTable;     // Appointment Table
    DefaultTableModel topTableModel;
    DefaultTableModel bottomTableModel;

    JButton topSelectBtn = new JButton("Select");
    JTextField topTextField = new JTextField();

    JButton bottomSelectBtn = new JButton("Select");
    JButton assignBtn = new JButton("Assign");
    JTextField bottomTextField = new JTextField();

    public JPanel AssignDoctorsGUI(int width, int height) {
        AssignDoctorsPanel.setSize(width, height);
        AssignDoctorsPanel.setLayout(null);

        // ---- Top Table for Doctors ----
        String[] topColumns = {"ID", "Name", "Phone"};
        topTableModel = new DefaultTableModel(topColumns, 0);
        topTable = new JTable(topTableModel);
        topTable.setFont(new Font("Arial", Font.PLAIN, 14));
        topTable.setRowHeight(25);

        JScrollPane topScroll = new JScrollPane(topTable);
        topScroll.setBounds(50, 50, width - 200, 150);
        AssignDoctorsPanel.add(topScroll);

        // Load doctors
        loadDoctors();

        // ---- Top Input for Doctor ID ----
        JLabel topLabel = new JLabel("Doctor ID:");
        topLabel.setBounds(50, 210, 80, 25);
        topTextField.setBounds(140, 210, 120, 25);
        topSelectBtn.setBounds(270, 210, 80, 25);

        AssignDoctorsPanel.add(topLabel);
        AssignDoctorsPanel.add(topTextField);
        AssignDoctorsPanel.add(topSelectBtn);

        // ---- Bottom Table for Appointments ----
        String[] bottomColumns = {"Appointment ID", "Patient ID", "Date", "Time", "Date Booked", "Doctor ID"};
        bottomTableModel = new DefaultTableModel(bottomColumns, 0);
        bottomTable = new JTable(bottomTableModel);
        bottomTable.setFont(new Font("Arial", Font.PLAIN, 14));
        bottomTable.setRowHeight(25);

        JScrollPane bottomScroll = new JScrollPane(bottomTable);
        bottomScroll.setBounds(50, 250, width - 200, 200);
        AssignDoctorsPanel.add(bottomScroll);

        // ---- Bottom Input for Appointment ID ----
        JLabel bottomLabel = new JLabel("Appointment ID:");
        bottomLabel.setBounds(50, 460, 120, 25);
        bottomTextField.setBounds(180, 460, 120, 25);
        bottomSelectBtn.setBounds(310, 460, 80, 25);
        assignBtn.setBounds(400, 460, 100, 25);

        AssignDoctorsPanel.add(bottomLabel);
        AssignDoctorsPanel.add(bottomTextField);
        AssignDoctorsPanel.add(bottomSelectBtn);
        AssignDoctorsPanel.add(assignBtn);

        // Load appointments
        loadAppointments();

        // ---- Top Select Button ----
        topSelectBtn.addActionListener(e -> {
            String doctorID = topTextField.getText().trim();
            UserTxt doctor = new UserTxt(doctorID);
            doctor.getGeneralDetails();
            if ("doctor".equals(doctor.role)) {
                JOptionPane.showMessageDialog(AssignDoctorsPanel, "Valid Doctor");
            } else {
                JOptionPane.showMessageDialog(AssignDoctorsPanel, "Invalid Doctor ID");
            }
        });

        // ---- Bottom Select Button ----
        bottomSelectBtn.addActionListener(e -> {
            String appointmentID = bottomTextField.getText().trim();
            boolean found = false;
            try (BufferedReader reader = new BufferedReader(new FileReader("Appointment.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts[0].equals(appointmentID)) {
                        found = true;
                        break;
                    }
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }

            if (found) {
                JOptionPane.showMessageDialog(AssignDoctorsPanel, "Valid Appointment ID");
            } else {
                JOptionPane.showMessageDialog(AssignDoctorsPanel, "Invalid Appointment ID");
            }
        });

        // ---- Assign Button ----
        assignBtn.addActionListener(e -> {
            String doctorID = topTextField.getText().trim();
            String appointmentID = bottomTextField.getText().trim();

            UserTxt doctor = new UserTxt(doctorID);
            doctor.getGeneralDetails();
            if (!"doctor".equals(doctor.role)) {
                JOptionPane.showMessageDialog(AssignDoctorsPanel, "Invalid doctor ID");
                return;
            }

            int doctorCount = 0;
            boolean appointmentFound = false;
            StringBuilder fileContent = new StringBuilder();

            try (BufferedReader reader = new BufferedReader(new FileReader("Appointment.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");

                    if (doctorID.equals(parts.length >= 6 ? parts[5] : "")) {
                        doctorCount++;
                    }

                    if (appointmentID.equals(parts[0])) {
                        appointmentFound = true;

                        // Update doctor ID (6th column if exists, else add it)
                        if (parts.length >= 6) {
                            parts[5] = doctorID;
                        } else {
                            // Extend if missing
                            String[] newParts = new String[6];
                            for (int i = 0; i < 5; i++) {
                                newParts[i] = (i < parts.length) ? parts[i] : "";
                            }
                            newParts[5] = doctorID;
                            parts = newParts;
                        }

                        // Rebuild line
                        String updatedLine = String.join(",", parts);

                        // Ensure it ends with ,null,null
                        if (!updatedLine.endsWith(",null,null")) {
                            updatedLine += ",null,null";
                        }

                        fileContent.append(updatedLine).append("\n");
                    } else {
                        // Keep original line (don’t strip existing ,null,null)
                        fileContent.append(line).append("\n");
                    }
                }

                if (!appointmentFound) {
                    JOptionPane.showMessageDialog(AssignDoctorsPanel, "Invalid Appointment ID");
                    return;
                }

                if (doctorCount >= 3) {
                    JOptionPane.showMessageDialog(AssignDoctorsPanel, "Doctor already has 3 appointments");
                    return;
                }

                try (FileWriter writer = new FileWriter("Appointment.txt")) {
                    writer.write(fileContent.toString());
                }

                // Refresh table
                loadAppointments();

                JOptionPane.showMessageDialog(AssignDoctorsPanel, "Doctor assigned successfully!");

            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(AssignDoctorsPanel, "Error updating appointment file");
            }
        });

        return AssignDoctorsPanel;
    }

    private void loadDoctors() {
        topTableModel.setRowCount(0); // clear
        try (BufferedReader reader = new BufferedReader(new FileReader("Users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5 && "doctor".equals(parts[4])) {
                    topTableModel.addRow(new String[]{parts[0], parts[1], parts[3]});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadAppointments() {
        bottomTableModel.setRowCount(0); // clear
        try (BufferedReader reader = new BufferedReader(new FileReader("Appointment.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                // Only show first 6 columns in table
                String[] row = new String[6];
                for (int i = 0; i < 6; i++) {
                    row[i] = (i < parts.length) ? parts[i] : "";
                }
                bottomTableModel.addRow(row);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
