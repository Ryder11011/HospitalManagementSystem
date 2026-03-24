package Customer;
import txtFileEditor.AppointmentEditor;
import txtFileEditor.UserTxt;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;

public class AppointmentHistory implements AppointmentEditor {

    //STUFF FOR THE MAIN GUI
    JPanel backPanel = new JPanel();
    JLabel background = new JLabel();
    JPanel userPanel = new JPanel();

    //COLOURS AND STUFF
    Color themeColor = new Color(45, 211, 195);
    Color darkTheme = new Color(29, 38, 59);

    //TIMER FOR A SWIFT ANIMATION
    Timer guiAppear;

    //STUFF FOR THE CUSTOMER'S DETAILS
    String username;

    //CONSTRUCTOR
    public AppointmentHistory(String Username) {
        username = Username;
    }

    public JPanel mainGUI(int width, int height) {
        //THE MAIN PANEL
        backPanel.setSize(width, height);
        backPanel.setLayout(null);
        backPanel.setVisible(true);

        //FOR THE BACKGROUND PIC
        ImageIcon backgroundImg = new ImageIcon("src/Pictures/background.jpg");
        background.setIcon(backgroundImg);
        background.setLayout(null);
        background.setSize(width, height);
        background.setLocation(0, 0);
        backPanel.add(background);

        //FOR THE USER PANEL
        userPanel.setSize(400, 800);
        userPanel.setLocation((backPanel.getWidth() / 2) - (userPanel.getWidth() / 2), 50);
        userPanel.setBackground(themeColor);
        userPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        background.add(userPanel);

        int maxHeight = 600;
        userPanel.setSize(0,0);
        guiAppear = new Timer(1, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                userPanel.setSize(userPanel.getWidth() + 3, userPanel.getHeight() + 3);
                userPanel.setLocation((backPanel.getWidth() / 2) - (userPanel.getWidth() / 2),
                        (backPanel.getHeight() / 2) - (userPanel.getHeight() / 2));
                userPanel.setBackground(darkTheme);
                if (userPanel.getHeight() == maxHeight) {
                    guiAppear.stop();

                    //TO ADD THE REST OF THE UI TO THE PANEL
                    addUI(userPanel.getWidth(), userPanel.getHeight());
                    addUserPanel();
                }
            }
        });
        guiAppear.start();

        return backPanel;
    }

    public void addUserPanel() {
        background.remove(userPanel);
        background.repaint();
        background.revalidate();
        JScrollPane scrollPanel = new JScrollPane(userPanel, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPanel.setBounds((int)userPanel.getLocation().getX(), (int)userPanel.getLocation().getY(), userPanel.getWidth(), userPanel.getHeight());
        scrollPanel.getVerticalScrollBar().setBackground(darkTheme);
        scrollPanel.getVerticalScrollBar().setForeground(themeColor);
        background.add(scrollPanel);
    }


    public void addUI(int width, int height) {
        ArrayList<String> allAppointments = getCustomerInfo(username);
        int size = 0;

        if (allAppointments.isEmpty()) {
            userPanel.setLayout(null);
            JLabel amount = new JLabel();
            amount.setText("You Don't Have any Appointments");
            amount.setFont(new Font("Arial", Font.BOLD, 25));
            amount.setSize(amount.getPreferredSize().width, 51);
            amount.setLocation((userPanel.getWidth() / 2) - (amount.getWidth() / 2),
                    (userPanel.getHeight() / 2) - (amount.getHeight() / 2));
            amount.setForeground(themeColor);
            userPanel.add(amount);
        }
        else {
            userPanel.setPreferredSize(new Dimension(width, height));
            for (String Appointments : allAppointments) {
                //FOR THE DETAILS FROM THE TXT FILE
                String[] appointmentDetails = Appointments.split(",");

                String doctorName = "Doctor not Assigned Yet";
                //GET NAME OF THE DOCTOR
                if (!Objects.equals(appointmentDetails[5], "NULL")) {
                    UserTxt getName = new UserTxt(appointmentDetails[5]);
                    doctorName = getName.getName();
                }

                //FOR THE GUI STUFF
                JPanel newPanel = new JPanel();
                JLabel dateWhenBookedLbl = new JLabel();
                JLabel dateBookedLbl = new JLabel();
                JLabel doctorAssignedLbl = new JLabel();
                JLabel feedback = new JLabel();
                JLabel pendingLbl = new JLabel();
                newPanel.setLayout(null);

                //SET THE LOCATIONS OF THE LABELS
                dateWhenBookedLbl.setText("Date When Booked : " + appointmentDetails[4]);
                dateWhenBookedLbl.setFont(new Font("Arial", Font.BOLD, 16));
                dateWhenBookedLbl.setSize(width - 40, 15);
                dateWhenBookedLbl.setVisible(true);
                dateWhenBookedLbl.setBackground(darkTheme);
                dateWhenBookedLbl.setLocation(10, 20);
                newPanel.add(dateWhenBookedLbl);

                dateBookedLbl.setText("Date Booked: " + appointmentDetails[2]);
                dateBookedLbl.setFont(new Font("Arial", Font.BOLD, 16));
                dateBookedLbl.setSize(width - 40, 15);
                dateBookedLbl.setVisible(true);
                dateBookedLbl.setBackground(darkTheme);
                dateBookedLbl.setLocation(10, 40);
                newPanel.add(dateBookedLbl);

                doctorAssignedLbl.setText("Doctor Assigned : " + doctorName);
                doctorAssignedLbl.setFont(new Font("Arial", Font.BOLD, 16));
                doctorAssignedLbl.setSize(width - 40, 19);
                doctorAssignedLbl.setVisible(true);
                doctorAssignedLbl.setBackground(darkTheme);
                doctorAssignedLbl.setLocation(10, 60);
                newPanel.add(doctorAssignedLbl);

                if (!appointmentDetails[6].equals("null")) {
                    feedback.setText("Feedback from Doctor : " + appointmentDetails[6]);
                    feedback.setFont(new Font("Arial", Font.BOLD, 16));
                    feedback.setSize(width - 40, 19);
                    feedback.setVisible(true);
                    feedback.setBackground(darkTheme);
                    feedback.setLocation(10, 75);
                    newPanel.add(feedback);

                    dateWhenBookedLbl.setLocation(10, 15);
                    dateBookedLbl.setLocation(10, 35);
                    doctorAssignedLbl.setLocation(10, 55);
                }

                String dateCheck = dateChecker(appointmentDetails[2]);
                if (Objects.equals(dateCheck, "today")) {
                    pendingLbl.setSize(50, 50);
                    pendingLbl.setLocation(500, 10);
                    ImageIcon img = new ImageIcon("src/Pictures/expired.png");
                    pendingLbl.setIcon(img);
                    newPanel.add(pendingLbl);
                }
                else if (Objects.equals(dateCheck, "before today")) {
                    pendingLbl.setSize(50, 50);
                    pendingLbl.setLocation(500, 10);
                    ImageIcon img = new ImageIcon("src/Pictures/check-button.png");
                    pendingLbl.setIcon(img);
                    newPanel.add(pendingLbl);
                }
                else if (Objects.equals(dateCheck, "after today")) {
                    pendingLbl.setSize(50, 50);
                    pendingLbl.setLocation(500, 10);
                    ImageIcon img = new ImageIcon("src/Pictures/clock.png");
                    pendingLbl.setIcon(img);
                    newPanel.add(pendingLbl);
                }

                newPanel.setPreferredSize(new Dimension(width - 40, 100));
                newPanel.setBackground(themeColor);
                userPanel.add(newPanel);

                size += 100 + 5;
            }

            userPanel.setPreferredSize(new Dimension(width - 40, size));
            userPanel.revalidate();
            userPanel.repaint();
        }
    }

    public String dateChecker(String dateStr) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/MMMM/yyyy", Locale.ENGLISH);
        LocalDate inputDate = LocalDate.parse(dateStr, formatter);
        LocalDate today = LocalDate.now();

        if (inputDate.isBefore(today)) {

            return "before today";

        } else if (inputDate.isAfter(today)) {

            return "after today";

        } else {

            return "today";
        }
    }


}
