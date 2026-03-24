package Manager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class ViewAppointmentsGUI {

    Color themeColor = new Color(45, 211, 195);
    JPanel RequestFrame = new JPanel();
    JLabel backLabel = new JLabel();
    JPanel userPanel = new JPanel();

    public JPanel appointmentsGUI(int width, int height) {
        RequestFrame.setSize(width, height);
        RequestFrame.setLayout(null);

        // Background
        ImageIcon background = new ImageIcon("src/Pictures/background.jpg");
        backLabel.setSize(RequestFrame.getWidth(), RequestFrame.getHeight());
        backLabel.setIcon(background);
        backLabel.setLayout(null);
        RequestFrame.add(backLabel);

        // Inner panel
        userPanel.setLayout(new BorderLayout());
        userPanel.setBackground(themeColor);
        userPanel.setBounds(50, 50, width - 100, height - 100);
        backLabel.add(userPanel);

        // Title
        JLabel title = new JLabel("All Appointments");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        userPanel.add(title, BorderLayout.NORTH);

        // Load appointments into table
        JTable table = loadAppointmentsTable();
        JScrollPane scrollPane = new JScrollPane(table);
        userPanel.add(scrollPane, BorderLayout.CENTER);

        return RequestFrame;
    }

    private JTable loadAppointmentsTable() {
        // Updated columns to match your latest file format
        String[] columns = {
                "Appointment No", "Customer ID", "Date", "Time",
                "Date Booked", "Doctor ID", "FeedBack"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        File file = new File("Appointment.txt");
        if (!file.exists()) {
            return new JTable(model); // Empty table if file missing
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Split into parts
                String[] data = line.split(",");

                // Handle missing doctor or charges (replace NULL with "")
                for (int i = 0; i < data.length; i++) {
                    if (data[i].equalsIgnoreCase("NULL")) {
                        data[i] = "";
                    }
                }

                // Only add rows that match expected column size
                if (data.length >= columns.length) {
                    // Take only the first 7 values (ignore extras)
                    String[] row = new String[columns.length];
                    for (int i = 0; i < columns.length; i++) {
                        row[i] = (i < data.length) ? data[i].trim() : "";
                    }
                    model.addRow(row);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        JTable table = new JTable(model);
        table.setEnabled(false); // Read-only
        table.setFillsViewportHeight(true);
        return table;
    }
}
