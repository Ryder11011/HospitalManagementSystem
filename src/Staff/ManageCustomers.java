package Staff;

import txtFileEditor.UserTxt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class ManageCustomers {
    JPanel ManageCustomersPanel = new JPanel();

    // Buttons
    JButton create = new JButton("Create");
    JButton update = new JButton("Update");
    JButton delete = new JButton("Delete");

    // Text box
    JTextField customerField = new JTextField();

    // Table
    JTable customerTable;
    DefaultTableModel tableModel;

    // Panel for editing user details
    JPanel editPanel = new JPanel(new GridLayout(5, 2, 10, 10));
    JTextField nameField = new JTextField();
    JTextField passwordField = new JTextField();
    JTextField phoneField = new JTextField();

    JButton saveBtn = new JButton("Save");
    JButton cancelBtn = new JButton("Cancel");

    // Mode tracking
    String mode = ""; // "create" or "update"

    public JPanel ManageCustomersGUI(int width, int height) {
        ManageCustomersPanel.setSize(width, height);
        ManageCustomersPanel.setLayout(new BorderLayout());

        // ---- Table setup ----
        String[] columns = {"ID", "Name", "Phone Number"};
        tableModel = new DefaultTableModel(columns, 0);
        customerTable = new JTable(tableModel);
        customerTable.setFont(new Font("Arial", Font.PLAIN, 14));
        customerTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(customerTable);
        ManageCustomersPanel.add(scrollPane, BorderLayout.CENTER);

        // ---- Control panel (bottom) ----
        JPanel controlPanel = new JPanel();
        controlPanel.add(create);
        controlPanel.add(update);
        controlPanel.add(delete);

        controlPanel.add(new JLabel("Insert ID:"));
        customerField.setPreferredSize(new Dimension(200, 30));
        controlPanel.add(customerField);

        ManageCustomersPanel.add(controlPanel, BorderLayout.SOUTH);

        // ---- Edit panel (hidden initially) ----
        editPanel.add(new JLabel("Name:"));
        editPanel.add(nameField);
        editPanel.add(new JLabel("Password:"));
        editPanel.add(passwordField);
        editPanel.add(new JLabel("Phone:"));
        editPanel.add(phoneField);
        editPanel.add(saveBtn);
        editPanel.add(cancelBtn);
        editPanel.setVisible(false);

        ManageCustomersPanel.add(editPanel, BorderLayout.EAST);

        // ---- Load initial table ----
        refreshTable();

        // ---- Button actions ----
        create.addActionListener(e -> handleCreate());
        update.addActionListener(e -> handleUpdate());
        delete.addActionListener(e -> handleDelete());

        saveBtn.addActionListener(e -> saveCustomer());
        cancelBtn.addActionListener(e -> {
            editPanel.setVisible(false);
            customerTable.setVisible(true);
        });

        return ManageCustomersPanel;
    }

    /**
     * Reload table with only customers from Users.txt
     */
    private void refreshTable() {
        tableModel.setRowCount(0);
        try (BufferedReader br = new BufferedReader(new FileReader("Users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                if (details.length >= 5 && "customer".equals(details[4])) {
                    tableModel.addRow(new Object[]{details[0], details[1], details[3]});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleCreate() {
        String id = customerField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(ManageCustomersPanel, "Please enter an ID");
            return;
        }
        UserTxt user = new UserTxt(id);
        if (user.emailExist(id)) {
            JOptionPane.showMessageDialog(ManageCustomersPanel, "User already exists!");
        } else {
            mode = "create";
            customerTable.setVisible(false);
            editPanel.setVisible(true);

            nameField.setText("");
            passwordField.setText("");
            phoneField.setText("");
        }
    }

    private void handleUpdate() {
        String id = customerField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(ManageCustomersPanel, "Please enter an ID");
            return;
        }
        UserTxt user = new UserTxt(id);
        if (!user.emailExist(id)) {
            JOptionPane.showMessageDialog(ManageCustomersPanel, "User not found!");
            return;
        }
        user.getGeneralDetails();
        if (!"customer".equals(user.role)) {
            JOptionPane.showMessageDialog(ManageCustomersPanel, "Not a customer!");
            return;
        }

        mode = "update";
        customerTable.setVisible(false);
        editPanel.setVisible(true);

        nameField.setText(user.name);
        passwordField.setText(user.getPassword());
        phoneField.setText(user.phoneNumber);
    }

    private void handleDelete() {
        String id = customerField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(ManageCustomersPanel, "Please enter an ID");
            return;
        }
        UserTxt user = new UserTxt(id);
        if (!user.emailExist(id)) {
            JOptionPane.showMessageDialog(ManageCustomersPanel, "User not found!");
            return;
        }
        user.getGeneralDetails();
        if (!"customer".equals(user.role)) {
            JOptionPane.showMessageDialog(ManageCustomersPanel, "Not a customer!");
            return;
        }

        String result = user.deleteUser();
        if ("done".equals(result)) {
            JOptionPane.showMessageDialog(ManageCustomersPanel, "User deleted!");
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(ManageCustomersPanel, "Delete failed!");
        }
    }

    private void saveCustomer() {
        String id = customerField.getText().trim();
        String name = nameField.getText().trim();
        String pass = passwordField.getText().trim();
        String phone = phoneField.getText().trim();

        if ("create".equals(mode)) {
            UserTxt user = new UserTxt(id, name, pass, phone, "customer");
            String result = user.addUser();
            if ("done".equals(result)) {
                JOptionPane.showMessageDialog(ManageCustomersPanel, "Customer created!");
            } else {
                JOptionPane.showMessageDialog(ManageCustomersPanel, "Create failed!");
            }
        } else if ("update".equals(mode)) {
            // simplest update = delete old, add new
            UserTxt oldUser = new UserTxt(id);
            oldUser.deleteUser();

            UserTxt newUser = new UserTxt(id, name, pass, phone, "customer");
            String result = newUser.addUser();
            if ("done".equals(result)) {
                JOptionPane.showMessageDialog(ManageCustomersPanel, "Customer updated!");
            } else {
                JOptionPane.showMessageDialog(ManageCustomersPanel, "Update failed!");
            }
        }

        // reset UI
        editPanel.setVisible(false);
        customerTable.setVisible(true);
        refreshTable();
    }
}
