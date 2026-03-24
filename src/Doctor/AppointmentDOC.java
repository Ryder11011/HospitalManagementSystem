package Doctor;

import txtFileEditor.UserTxt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class AppointmentDOC {


    // To display all appointments in a JTable
    public JTable tblAppointment;
    //loads data into JTable
    public JTable loadTable(String filepath, String[] colNames) {
        UserTxt user;
        UserTxt doc;
        DefaultTableModel model = new DefaultTableModel(colNames, 0);
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 6) {
                    user = new UserTxt(data[1]);
                    doc =  new UserTxt(data[5]);
                    String customerName = user.getName();
                    String docname = doc.getName();
                    // Columns: Appointment_ID, Customer Name, Date, Time, Doctor Email
                    model.addRow(new Object[]{
                            data[0], customerName, data[2], data[3], docname
                    });
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading appointments:\n" + e.getMessage());
        }
        JTable table = new JTable(model);
        table.setOpaque(false);
        table.setFillsViewportHeight(true);
        return table;
    }


    // To get the JPanel containing the JTable
    public JPanel getPanel(int width, int height){
        JPanel panel = new JPanel();
        panel.setSize(width,height);
        panel.setVisible(true);
        panel.setOpaque(false);


        tblAppointment = loadTable("Appointment.txt",new String[]{"Appointment ID","Customer","Date","Time","Doctor"});
        JScrollPane scrollPane = new JScrollPane(tblAppointment);
        scrollPane.setPreferredSize(new Dimension(width - 100, height - 100));
        panel.add(scrollPane);
        // Show details on row click
        tblAppointment.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tblAppointment.getSelectedRow();
                String[] details = appointmentCheck(row, tblAppointment);
                JOptionPane.showMessageDialog(panel,
                        "Patient: " + details[1] + "\nDate: " + details[2] + "\nTime: " + details[3] +
                                "\nDoctor: " + details[4] ,
                        "Appointment Details", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        return panel;
    }

    //To check a particular appointment's details
    public String[] appointmentCheck(int rowIndex, JTable table){
        int columnCount = table.getColumnCount();
        String[] appointmentDetail = new String[columnCount];

        for (int i = 0;i <columnCount ; i++){
            Object value  = table.getValueAt(rowIndex,i);
            appointmentDetail[i] = value != null ? value.toString() : "";
        }
        return appointmentDetail;
    }



}
