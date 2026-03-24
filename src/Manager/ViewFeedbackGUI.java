package Manager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class ViewFeedbackGUI {

    Color themeColor = new Color(45, 211, 195);
    JPanel RequestFrame = new JPanel();
    JLabel backLabel = new JLabel();
    JPanel userPanel = new JPanel();

    public JPanel feedbackGUI(int width, int height) {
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
        JLabel title = new JLabel("All Feedback & Comments");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        userPanel.add(title, BorderLayout.NORTH);

        // Load feedback into table
        JTable table = loadFeedbackTable();
        JScrollPane scrollPane = new JScrollPane(table);
        userPanel.add(scrollPane, BorderLayout.CENTER);

        return RequestFrame;
    }

    private JTable loadFeedbackTable() {
        // Updated to match your file format (6 columns)
        String[] columns = {
                "Feedback ID",
                "Customer Email",
                "Doctor ID",
                "Doctor Name",
                "Comment",
                "Rating"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        File file = new File("feedback.txt");
        if (!file.exists()) {
            return new JTable(model); // Empty table if file missing
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Format: FeedbackID,CustomerEmail,DoctorID,DoctorName,Comment,Rating
                String[] data = line.split(",", 6); // <-- limit to 6 to avoid splitting comment commas
                if (data.length == columns.length) {
                    model.addRow(data);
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
