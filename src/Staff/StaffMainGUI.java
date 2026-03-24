package Staff;

import MainPage.MainPageGUI;
import txtFileEditor.UserTxt;

public class StaffMainGUI extends MainPageGUI {

    public StaffMainGUI(String username) {
        userEmail = username;
        mainGUI();
        UserTxt getName = new UserTxt(username);
        name = getName.getName();

        button1.setVisible(false);
        button2.setText("Manage Customers");
        button3.setText("Assign Doctor");
        button4.setText("Collect Payment");
    }


    @Override
    public void button1Functions() {

    }

    @Override
    public void button2Functions() {
       ManageCustomers panel = new ManageCustomers();
        addPanel = panel.ManageCustomersGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);

    }

    @Override
    public void button3Functions() {
        AssignDoctors panel = new AssignDoctors();
        addPanel = panel.AssignDoctorsGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);

    }

    @Override
    public void button4Functions() {
        CollectPayment panel = new CollectPayment();
        addPanel = panel.CollectPaymentGUI(mainPanel.getWidth(), mainPanel.getHeight());
        mainPanel.add(addPanel);


    }
}
