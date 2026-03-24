package Customer;
import MainPage.*;
import txtFileEditor.*;

import java.awt.*;

public class MainCustomerForm extends MainPageGUI {

    public MainCustomerForm(String username) {
        userEmail = username;
        mainGUI();
        UserTxt getName = new UserTxt(username);
        name = getName.getName();

        button1.setText("Make An Appointment");
        button2.setText("Appointment History");
        button3.setText("App Money");
        button4.setText("Feedback");

        button1.setForeground(new Color(45, 211, 195));
        button2.setForeground(new Color(45, 211, 195));
        button3.setForeground(new Color(45, 211, 195));
        button4.setForeground(new Color(45, 211, 195));
        logOutBtn.setForeground(new Color(45, 211, 195));
        profileName.setForeground(new Color(45, 211, 195));
    }

    @Override
    public void button1Functions() {
        RequestAppointmentGUI appointment = new RequestAppointmentGUI(userEmail);
        addPanel = appointment.appointmentGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);
    }

    @Override
    public void button2Functions() {
        AppointmentHistory appointmentHistory = new AppointmentHistory(userEmail);
        addPanel = appointmentHistory.mainGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);
    }

    @Override
    public void button3Functions() {
        appMoney appMoney = new appMoney(userEmail);
        addPanel = appMoney.appMoneyGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);
    }

    @Override
    public void button4Functions() {
        FeedBackPage feedBackPage = new FeedBackPage(userEmail);
        addPanel = feedBackPage.mainGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);
    }
}
