package Manager;

import txtFileEditor.UserTxt;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class ManageUsersGUI {

    Color themeColor = new Color(45, 211, 195);
    JPanel RequestFrame = new JPanel();
    JLabel backLabel = new JLabel();
    JPanel userPanel = new JPanel();

    JButton managerBtn = new JButton();
    JButton staffBtn = new JButton();
    JButton doctorBtn = new JButton();
    JButton customerBtn = new JButton();

    public JPanel usersGUI(int width, int height) {
        RequestFrame.setSize(width, height);
        RequestFrame.setLayout(null);

        ImageIcon background = new ImageIcon("src/Pictures/background.jpg");
        backLabel.setSize(RequestFrame.getWidth(), RequestFrame.getHeight());
        backLabel.setIcon(background);
        backLabel.setLayout(null);
        RequestFrame.add(backLabel);

        userPanel.setLayout(null);
        userPanel.setBackground(themeColor);
        userPanel.setBounds(50, 50, width - 100, height - 100);
        backLabel.add(userPanel);

        addRoleSelectionUI(userPanel.getWidth(), userPanel.getHeight());
        return RequestFrame;
    }

    private void addRoleSelectionUI(int width, int height) {
        userPanel.removeAll();

        managerBtn.setText("Managers");
        managerBtn.setBounds(width / 4 - 100, height / 4 - 100, 200, 200);
        userPanel.add(managerBtn);

        staffBtn.setText("Staff");
        staffBtn.setBounds(3 * width / 4 - 100, height / 4 - 100, 200, 200);
        userPanel.add(staffBtn);

        doctorBtn.setText("Doctors");
        doctorBtn.setBounds(width / 4 - 100, 3 * height / 4 - 100, 200, 200);
        userPanel.add(doctorBtn);

        customerBtn.setText("Customers");
        customerBtn.setBounds(3 * width / 4 - 100, 3 * height / 4 - 100, 200, 200);
        userPanel.add(customerBtn);

        managerBtn.addActionListener(e -> showCRUDMenu("Manager"));
        staffBtn.addActionListener(e -> showCRUDMenu("Staff"));
        doctorBtn.addActionListener(e -> showCRUDMenu("Doctor"));
        customerBtn.addActionListener(e -> showCRUDMenu("Customer"));

        userPanel.revalidate();
        userPanel.repaint();
    }

    private void showCRUDMenu(String role) {
        userPanel.removeAll();

        JLabel title = new JLabel("Manage " + role + "s");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(20, 20, 300, 30);
        userPanel.add(title);

        JButton createBtn = new JButton("Create " + role);
        createBtn.setBounds(50, 80, 200, 40);
        userPanel.add(createBtn);

        JButton readBtn = new JButton("View " + role + "s");
        readBtn.setBounds(50, 140, 200, 40);
        userPanel.add(readBtn);

        JButton updateBtn = new JButton("Update " + role);
        updateBtn.setBounds(50, 200, 200, 40);
        userPanel.add(updateBtn);

        JButton deleteBtn = new JButton("Delete " + role);
        deleteBtn.setBounds(50, 260, 200, 40);
        userPanel.add(deleteBtn);

        JButton backBtn = new JButton("← Back");
        backBtn.setBounds(50, 320, 200, 40);
        userPanel.add(backBtn);

        // CREATE USER
        createBtn.addActionListener(e -> {
            JTextField email = new JTextField();
            JTextField name = new JTextField();
            JTextField password = new JTextField();
            JTextField phone = new JTextField();

            Object[] inputs = {
                    "Email:", email,
                    "Name:", name,
                    "Password:", password,
                    "Phone Number:", phone
            };

            int option = JOptionPane.showConfirmDialog(userPanel, inputs,
                    "Create " + role, JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION) {
                UserTxt newUser = new UserTxt(
                        email.getText(),
                        name.getText(),
                        password.getText(),
                        phone.getText(),
                        role.toLowerCase()
                );
                String result = newUser.addUser();
                if (result.equals("done")) {
                    JOptionPane.showMessageDialog(userPanel, role + " created successfully!");
                } else {
                    JOptionPane.showMessageDialog(userPanel, "Failed to create " + role);
                }
            }
        });

        // READ USERS
        readBtn.addActionListener(e -> {
            try (BufferedReader br = new BufferedReader(new FileReader("Users.txt"))) {
                StringBuilder data = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    String[] details = line.split(",");
                    if (details.length == 5 && details[4].equalsIgnoreCase(role.toLowerCase())) {
                        data.append("Email: ").append(details[0])
                                .append(", Name: ").append(details[1])
                                .append(", Phone: ").append(details[3])
                                .append("\n");
                    }
                }
                if (data.length() == 0) {
                    JOptionPane.showMessageDialog(userPanel, "No " + role + "s found.");
                } else {
                    JTextArea area = new JTextArea(data.toString());
                    area.setEditable(false);
                    JScrollPane scroll = new JScrollPane(area);
                    scroll.setPreferredSize(new Dimension(400, 200));
                    JOptionPane.showMessageDialog(userPanel, scroll, role + " List", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(userPanel, "Error reading Users.txt");
            }
        });

        // UPDATE USER (Name or Phone for now)
        updateBtn.addActionListener(e -> {
            String email = JOptionPane.showInputDialog("Enter " + role + " Email:");
            if (email == null || email.isEmpty()) return;

            String[] options = {"Name", "Phone Number"};
            String choice = (String) JOptionPane.showInputDialog(null,
                    "What do you want to update?",
                    "Update User",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]);

            if (choice != null) {
                String newValue = JOptionPane.showInputDialog("Enter new " + choice + ":");
                if (newValue != null && !newValue.isEmpty()) {
                    UserTxt user = new UserTxt(email);
                    user.getGeneralDetails();
                    if (choice.equals("Name")) {
                        user.name = newValue;
                        JOptionPane.showMessageDialog(userPanel, user.editName());
                    } else if (choice.equals("Phone Number")) {
                        user.phoneNumber = newValue;
                        JOptionPane.showMessageDialog(userPanel, user.editPhoneNumber());
                    }
                }
            }
        });

        // DELETE USER
        deleteBtn.addActionListener(e -> {
            String email = JOptionPane.showInputDialog("Enter " + role + " Email to delete:");
            if (email != null && !email.isEmpty()) {
                try {
                    File inputFile = new File("Users.txt");
                    File tempFile = new File("Users_temp.txt");

                    BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                    BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

                    String line;
                    boolean deleted = false;
                    while ((line = reader.readLine()) != null) {
                        String[] details = line.split(",");
                        if (details.length == 5 && details[0].equals(email) &&
                                details[4].equalsIgnoreCase(role.toLowerCase())) {
                            deleted = true; // skip writing this line
                        } else {
                            writer.write(line + System.lineSeparator());
                        }
                    }
                    writer.close();
                    reader.close();

                    if (deleted) {
                        inputFile.delete();
                        tempFile.renameTo(inputFile);
                        JOptionPane.showMessageDialog(userPanel, role + " deleted successfully!");
                    } else {
                        tempFile.delete();
                        JOptionPane.showMessageDialog(userPanel, role + " not found.");
                    }

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(userPanel, "Error deleting user.");
                }
            }
        });

        // BACK BUTTON
        backBtn.addActionListener(e -> addRoleSelectionUI(userPanel.getWidth(), userPanel.getHeight()));

        userPanel.revalidate();
        userPanel.repaint();
    }
}
