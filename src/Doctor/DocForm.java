package Doctor;

import MainPage.*;
import txtFileEditor.*;

import javax.swing.*;
import java.awt.*;


public class DocForm extends MainPageGUI {


    public DocForm(String username) {
        userEmail = username;
        mainGUI();
        UserTxt getName = new UserTxt(username);
        name = getName.getName();
        button1.setText("Appointments");

        ImageIcon appointmentIcon = new ImageIcon("src/Pictures/Aptmnt.png");
        button1.setIcon(appointmentIcon);
        button1.setHorizontalAlignment(SwingConstants.LEFT);
        button1.setIconTextGap(((400 / 2) - 32) - 35);
        button2.setText("Enter Charges/Feedback");
        ImageIcon chargeIcon = new ImageIcon("src/Pictures/money (Custom).png");
        button2.setIcon(chargeIcon);
        button2.setHorizontalAlignment(SwingConstants.LEFT);
        button2.setIconTextGap(((400 / 2) - 32) - 35);
        ImageIcon historyIcon = new ImageIcon("src/Pictures/History (Custom).png");
        button3.setIcon(historyIcon);
        button3.setHorizontalAlignment(SwingConstants.LEFT);

        button3.setIconTextGap(((400 / 2) - 32) - 35);
        button3.setText("View History");
        button4.setVisible(false);


    }
    // Adding AppointmentDOC panel to mainPanel
    @Override
    public void button1Functions() {
        AppointmentDOC appointment = new AppointmentDOC();
        addPanel = appointment.getPanel(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);
    }


@Override
public void button2Functions() {
    try {
        // Clear mainPanel completely
        mainPanel.removeAll();

        // Create and add the new panel
        ChargesFeedback cf = new ChargesFeedback(userEmail);
        addPanel = cf.getPanel(mainPanel.getWidth(), mainPanel.getHeight());

        // Force layout
        mainPanel.setLayout(new BorderLayout());
        mainPanel.add(addPanel, BorderLayout.CENTER);

        // Refresh display
        mainPanel.revalidate();
        mainPanel.repaint();

    } catch (Exception e) {
        System.err.println("ERROR in button2Functions(): " + e.getMessage());
        e.printStackTrace();
    }
}

    @Override
    public void button3Functions() {
        HistoryPanel panel = new HistoryPanel(userEmail);
        addPanel = panel.getPanel(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);
    }

    @Override
    public void button4Functions() {

    }
}


