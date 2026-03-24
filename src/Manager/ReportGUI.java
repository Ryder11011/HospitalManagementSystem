package Manager;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.List;
import java.util.Map;

public class ReportGUI {

    Color themeColor = new Color(45, 211, 195);
    JPanel RequestFrame = new JPanel();
    JLabel backLabel = new JLabel();
    JPanel userPanel = new JPanel();

    JButton byDoctorBtn = new JButton("Appointments by Doctor");
    JButton feedbackBtn = new JButton("Feedback Ratings");
    JButton userSummaryBtn = new JButton("User Summary");

    public JPanel reportGUI(int width, int height) {
        RequestFrame.setSize(width, height);
        RequestFrame.setLayout(null);

        // Background
        ImageIcon background = new ImageIcon("src/Pictures/background.jpg");
        backLabel.setSize(RequestFrame.getWidth(), RequestFrame.getHeight());
        backLabel.setIcon(background);
        backLabel.setLayout(null);
        RequestFrame.add(backLabel);

        // Inner panel
        userPanel.setLayout(null);
        userPanel.setBackground(themeColor);
        userPanel.setBounds(50, 50, width - 100, height - 100);
        backLabel.add(userPanel);

        addReportSelectionUI(userPanel.getWidth(), userPanel.getHeight());
        return RequestFrame;
    }

    private void addReportSelectionUI(int width, int height) {
        userPanel.removeAll();

        byDoctorBtn.setBounds(width / 3 - 100, height / 3 - 100, 200, 200);
        userPanel.add(byDoctorBtn);

        feedbackBtn.setBounds(2 * width / 3 - 100, height / 3 - 100, 200, 200);
        userPanel.add(feedbackBtn);

        userSummaryBtn.setBounds(width / 2 - 100, 2 * height / 3 - 100, 200, 200);
        userPanel.add(userSummaryBtn);

        byDoctorBtn.addActionListener(e -> showReport("doctor"));
        feedbackBtn.addActionListener(e -> showReport("feedback"));
        userSummaryBtn.addActionListener(e -> showReport("userSummary"));

        userPanel.revalidate();
        userPanel.repaint();
    }

    private void showReport(String type) {
        userPanel.removeAll();

        JLabel title = new JLabel("Report: " + type.toUpperCase());
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(20, 20, 500, 30);
        userPanel.add(title);

        JPanel chartPanel = new JPanel(new BorderLayout());
        chartPanel.setBounds(50, 70, userPanel.getWidth() - 100, userPanel.getHeight() - 150);
        userPanel.add(chartPanel);

        JButton backBtn = new JButton("← Back");
        backBtn.setBounds(50, userPanel.getHeight() - 70, 200, 40);
        userPanel.add(backBtn);
        backBtn.addActionListener(e -> addReportSelectionUI(userPanel.getWidth(), userPanel.getHeight()));

        switch (type) {
            case "doctor": {
                Map<String, Integer> doctorData = loadAppointmentsByDoctor();
                chartPanel.add(new SimpleBarChart(doctorData, "Appointments by Doctor", "Doctor", "Appointments"),
                        BorderLayout.CENTER);
                break;
            }
            case "feedback": {
                Map<String, Double> feedbackData = loadFeedbackByDoctor();
                chartPanel.add(new SimpleBarChartDouble(feedbackData, "Feedback Ratings per Doctor", "Doctor", "Average Rating"),
                        BorderLayout.CENTER);
                break;
            }
            case "userSummary": {
                Map<String, Integer> roleData = loadUsersByRole();
                chartPanel.add(new SimplePieChart(roleData, "Users by Role"), BorderLayout.CENTER);
                break;
            }
        }

        userPanel.revalidate();
        userPanel.repaint();
    }
    private Map<String, String> loadDoctorNames() {
        Map<String, String> map = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("Users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 5) {
                    String userId = data[0].trim();   // user ID (email or code)
                    String name = data[1].trim();     // actual name
                    String role = data[4].trim();     // role
                    if (role.equalsIgnoreCase("doctor")) {
                        map.put(userId, name); // ID → Doctor Name
                    }
                }
            }
        } catch (IOException ignored) {}
        return map;
    }


    // === Data Loading ===
    private Map<String, Integer> loadAppointmentsByDoctor() {
        Map<String, Integer> map = new HashMap<>();
        Map<String, String> doctorNames = loadDoctorNames(); // ID → Name mapping

        try (BufferedReader br = new BufferedReader(new FileReader("Appointment.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 6) {
                    String doctorId = data[5].trim();

                    // Skip NULL or empty doctor IDs
                    if (doctorId.equalsIgnoreCase("NULL") || doctorId.isEmpty()) {
                        continue;
                    }

                    String doctorName = doctorNames.getOrDefault(doctorId, doctorId);
                    map.put(doctorName, map.getOrDefault(doctorName, 0) + 1);
                }
            }
        } catch (IOException ignored) {}
        return map;
    }


    private Map<String, Double> loadFeedbackByDoctor() {
        Map<String, List<Integer>> map = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("feedback.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 6) {
                    String doctorName = data[3].trim();  // Doctor Name (e.g., Dr. Lee)
                    int rating = Integer.parseInt(data[5].trim()); // Rating (last column)
                    map.computeIfAbsent(doctorName, k -> new ArrayList<>()).add(rating);
                }
            }
        } catch (IOException ignored) {}

        Map<String, Double> avgMap = new HashMap<>();
        for (String key : map.keySet()) {
            double avg = map.get(key).stream().mapToInt(i -> i).average().orElse(0);
            avgMap.put(key, avg);
        }
        return avgMap;
    }

    private Map<String, Integer> loadUsersByRole() {
        Map<String, Integer> map = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("Users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 5) {
                    String role = data[4].trim();
                    map.put(role, map.getOrDefault(role, 0) + 1);
                }
            }
        } catch (IOException ignored) {}
        return map;
    }
}

// ===== Custom Chart Panels =====

class SimpleBarChart extends JPanel {
    private Map<String, Integer> data;
    private String title, category, value;

    public SimpleBarChart(Map<String, Integer> data, String title, String category, String value) {
        this.data = data;
        this.title = title;
        this.category = category;
        this.value = value;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (data == null || data.isEmpty()) return;

        Graphics2D g2 = (Graphics2D) g;
        int width = getWidth() - 100;  // shrink chart width
        int height = getHeight() - 100; // shrink chart height

        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString(title, getWidth() / 2 - 80, 30);

        int barWidth = width / (data.size() * 2);
        int maxVal = data.values().stream().max(Integer::compare).orElse(1);

        int x = 80;
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            int barHeight = (int) ((double) entry.getValue() / maxVal * (height - 100));
            g2.setColor(Color.CYAN);
            g2.fillRect(x, height - barHeight, barWidth, barHeight);

            g2.setColor(Color.BLACK);
            g2.drawString(entry.getKey(), x, height + 20);
            g2.drawString(String.valueOf(entry.getValue()), x, height - barHeight - 10);

            x += barWidth * 2;
        }
    }
}

class SimpleBarChartDouble extends JPanel {
    private Map<String, Double> data;
    private String title, category, value;

    public SimpleBarChartDouble(Map<String, Double> data, String title, String category, String value) {
        this.data = data;
        this.title = title;
        this.category = category;
        this.value = value;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (data == null || data.isEmpty()) return;

        Graphics2D g2 = (Graphics2D) g;
        int width = getWidth() - 100;
        int height = getHeight() - 100;

        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString(title, getWidth() / 2 - 80, 30);

        int barWidth = width / (data.size() * 2);
        double maxVal = data.values().stream().max(Double::compare).orElse(1.0);

        int x = 80;
        for (Map.Entry<String, Double> entry : data.entrySet()) {
            int barHeight = (int) (entry.getValue() / maxVal * (height - 100));
            g2.setColor(Color.ORANGE);
            g2.fillRect(x, height - barHeight, barWidth, barHeight);

            g2.setColor(Color.BLACK);
            g2.drawString(entry.getKey(), x, height + 20);
            g2.drawString(String.format("%.1f", entry.getValue()), x, height - barHeight - 10);

            x += barWidth * 2;
        }
    }
}

class SimplePieChart extends JPanel {
    private Map<String, Integer> data;
    private String title;

    public SimplePieChart(Map<String, Integer> data, String title) {
        this.data = data;
        this.title = title;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (data == null || data.isEmpty()) return;

        Graphics2D g2 = (Graphics2D) g;
        int width = getWidth() - 100;
        int height = getHeight() - 100;

        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString(title, getWidth() / 2 - 60, 30);

        int total = data.values().stream().mapToInt(Integer::intValue).sum();
        int startAngle = 0;
        Color[] colors = {Color.CYAN, Color.ORANGE, Color.MAGENTA, Color.GREEN, Color.PINK};

        int i = 0;
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            int arcAngle = (int) Math.round(360.0 * entry.getValue() / total);
            g2.setColor(colors[i % colors.length]);
            g2.fillArc(80, 60, width - 100, height - 100, startAngle, arcAngle);

            g2.setColor(Color.BLACK);
            g2.drawString(entry.getKey() + " (" + entry.getValue() + ")", 50, height + 50 + i * 20);

            startAngle += arcAngle;
            i++;
        }
    }
}
