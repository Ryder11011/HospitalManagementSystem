package Staff;

import txtFileEditor.appMoneyUpdate;
import txtFileEditor.ReceiptTxt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class CollectPayment implements appMoneyUpdate {
    JPanel CollectPaymentPanel = new JPanel();

    JTable appointmentTable;
    JTable receiptTable;
    DefaultTableModel appointmentModel;
    DefaultTableModel receiptModel;

    JTextField appointmentIdField = new JTextField();
    JButton generateBtn = new JButton("Generate Receipt");

    public JPanel CollectPaymentGUI(int width, int height) {
        CollectPaymentPanel.setSize(width, height);
        CollectPaymentPanel.setLayout(new BorderLayout());

        // Panel for tables
        JPanel tablePanel = new JPanel(new GridLayout(2, 1, 10, 10));

        // Appointment table
        String[] appointmentCols = {"AppointmentID", "CustomerID", "Date", "Time", "DateBooked", "DoctorID", "Feedback", "Payment"};
        appointmentModel = new DefaultTableModel(appointmentCols, 0);
        appointmentTable = new JTable(appointmentModel);
        appointmentTable.setFont(new Font("Arial", Font.PLAIN, 14));
        appointmentTable.setRowHeight(25);
        tablePanel.add(new JScrollPane(appointmentTable));

        // Receipt table
        String[] receiptCols = {"ReceiptID", "CustomerID", "DoctorID", "Amount"};
        receiptModel = new DefaultTableModel(receiptCols, 0);
        receiptTable = new JTable(receiptModel);
        receiptTable.setFont(new Font("Arial", Font.PLAIN, 14));
        receiptTable.setRowHeight(25);
        tablePanel.add(new JScrollPane(receiptTable));

        CollectPaymentPanel.add(tablePanel, BorderLayout.CENTER);

        // Input panel
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Appointment ID:"));
        appointmentIdField.setPreferredSize(new Dimension(120, 25));
        inputPanel.add(appointmentIdField);
        inputPanel.add(generateBtn);

        CollectPaymentPanel.add(inputPanel, BorderLayout.SOUTH);

        // Load initial data
        loadAppointments();
        loadReceipts();

        // Button action
        generateBtn.addActionListener(e -> handleGenerate());

        return CollectPaymentPanel;
    }

    private void loadAppointments() {
        appointmentModel.setRowCount(0);
        try (BufferedReader br = new BufferedReader(new FileReader("Appointment.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                // Ensure at least 8 columns (pad missing ones)
                String[] row = new String[8];
                for (int i = 0; i < 8; i++) {
                    if (i < parts.length) {
                        row[i] = parts[i];
                    } else {
                        row[i] = "";
                    }
                }
                appointmentModel.addRow(row);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadReceipts() {
        receiptModel.setRowCount(0);
        try (BufferedReader br = new BufferedReader(new FileReader("Receipt.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    receiptModel.addRow(new String[]{parts[0], parts[1], parts[2], parts[3]});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleGenerate() {
        String appointmentId = appointmentIdField.getText().trim();
        if (appointmentId.isEmpty()) {
            JOptionPane.showMessageDialog(CollectPaymentPanel, "Enter an Appointment ID");
            return;
        }

        String customerID = "";
        String doctorID = "";
        String amount = "";
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader("Appointment.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 8 && parts[0].equals(appointmentId)) {
                    customerID = parts[1];
                    doctorID = parts[5];
                    amount = parts[7]; // payment column
                    found = true;
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (!found) {
            JOptionPane.showMessageDialog(CollectPaymentPanel, "Appointment not found or invalid format");
            return;
        }

        if (doctorID == null || doctorID.equals("NULL") || doctorID.isEmpty()) {
            JOptionPane.showMessageDialog(CollectPaymentPanel, "Appointment has no assigned doctor");
            return;
        }

        if (amount == null || amount.isEmpty()) {
            JOptionPane.showMessageDialog(CollectPaymentPanel, "No payment amount set for this appointment");
            return;
        }

        // Deduct from customer AppMoney
        addMoney("-" + amount, customerID);

        // Create new receipt
        ReceiptTxt receipt = new ReceiptTxt(customerID, doctorID, amount);
        receipt.createReceipt();

        JOptionPane.showMessageDialog(CollectPaymentPanel, "Receipt generated successfully!");

        // Refresh tables
        loadAppointments();
        loadReceipts();
    }
}
