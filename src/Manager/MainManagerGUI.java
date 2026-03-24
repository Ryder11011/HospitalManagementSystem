package Manager;
import MainPage.*;
import txtFileEditor.UserTxt;

import javax.swing.*;

public class MainManagerGUI extends MainPageGUI {

    public MainManagerGUI(String username) {
        userEmail = username;
        mainGUI();
        UserTxt getName = new UserTxt(username);
        name = getName.getName();

        button1.setText("Manage Users");
        button2.setText("View Appointments");
        button3.setText("View Feedback");
        button4.setText("Generate Report");
    }

    @Override
    public void button1Functions() {
        ManageUsersGUI users = new ManageUsersGUI();
        addPanel = users.usersGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);

    }

    @Override
    public void button2Functions() {
        ViewAppointmentsGUI appointments = new ViewAppointmentsGUI();
        addPanel = appointments.appointmentsGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    @Override
    public void button3Functions() {
        ViewFeedbackGUI feedback = new ViewFeedbackGUI();
        addPanel = feedback.feedbackGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    @Override
    public void button4Functions() {
        ReportGUI report = new ReportGUI();
        addPanel = report.reportGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);
        mainPanel.revalidate();
        mainPanel.repaint();
    }
}
