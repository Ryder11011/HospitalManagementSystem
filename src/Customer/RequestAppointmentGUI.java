package Customer;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;
import txtFileEditor.*;

public class RequestAppointmentGUI implements DateCodes,AppointmentEditor {

    //COLOURS AND STUFF
    Color themeColor = new Color(45, 211, 195);
    Color darkTheme = new Color(29, 38, 59);

    //THE MAIN STUFF FOR BACKGROUND
    JPanel requestFrame = new JPanel();
    JLabel backLabel = new JLabel();
    JLabel title = new JLabel();
    JPanel userPanel = new JPanel();
    JButton confirmBtn = new JButton();

    //TIMER FOR A SWIFT ANIMATION
    Timer guiAppear;

    //DATE STUFF
    JLabel daylbl = new JLabel();
    JLabel monthlbl = new JLabel();
    JLabel yearlbl = new JLabel();
    JLabel timelbl = new JLabel();

    //A LIST OF ALL THE TIMES THAT THE APPOINTMENT CAN BE BOOKED FOR
    String[] times = {"09:00", "11:00", "13:00", "15:00"};

    JComboBox<String> dayList = new JComboBox<>();
    JComboBox<String> monthList = new JComboBox<>();
    JComboBox<String> yearList = new JComboBox<>();
    JComboBox<String> timeList = new JComboBox<>(times);

    ArrayList<String> months = new ArrayList<>();
    ArrayList<String> year = new ArrayList<>();

    //FOR THE BACKEND
    int dayToday;
    int monthToday;
    int yearToday;
    String[] allMonths = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };

    //MORE FOR THE BACKEND AND TO UPDATE THE TXT FILE
    String bookedDate;
    String dateToday;
    String timeBooked;
    String username;


    public RequestAppointmentGUI(String Username) {
        username = Username;
    }

    //A METHOD THAT HELPS MAKE THE GUI
    public JPanel appointmentGUI(int width, int height) {

        //THIS IS THE PANEL THAT WILL BE ADDED TO THE MAIN PAGE
        requestFrame.setSize(width, height);
        requestFrame.setLayout(null);
        requestFrame.setVisible(true);

        //THIS IS FOR THE BACKGROUND THAT WILL SHOW ON THE GUI
        ImageIcon backgroundIMG = new ImageIcon("src/Pictures/background.jpg");
        backLabel.setSize(width, height);
        backLabel.setLocation(0, 0);
        backLabel.setLayout(null);
        backLabel.setVisible(true);
        backLabel.setIcon(backgroundIMG);
        requestFrame.add(backLabel);

        //THIS IS THE PANEL THAT CONTAINS ALL THE USER INTERACTIVE THING
        userPanel.setLayout(null);
        backLabel.add(userPanel);

        //int maxWidth = 800;
        int maxHeight = 600;
        userPanel.setSize(0,0);
        guiAppear = new Timer(1, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                userPanel.setSize(userPanel.getWidth() + 4, userPanel.getHeight() + 3);
                userPanel.setLocation((requestFrame.getWidth() / 2) - (userPanel.getWidth() / 2),50);
                userPanel.setBackground(darkTheme);
                if (userPanel.getHeight() == maxHeight) {
                    guiAppear.stop();

                    //TO ADD THE REST OF THE UI TO THE PANEL
                    addUI(userPanel.getWidth());
                }
            }
        });
        guiAppear.start();

        return requestFrame;
    }


    //A METHOD THAT ADDS THE USER INTERFACES TO THE PANELS
    public void addUI(int panelWidth) {
        //ADD THE LABELS TO THE PANELS
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setText("SELECT A DATE");
        FontMetrics fontStuff = title.getFontMetrics(new Font("Arial", Font.BOLD, 23));
        title.setForeground(themeColor);
        title.setSize(fontStuff.stringWidth(title.getText()), title.getPreferredSize().height);
        title.setLocation((panelWidth / 2) - (title.getWidth() / 2), 20);
        userPanel.add(title);

        daylbl.setFont(new Font("Arial", Font.BOLD, 16));
        daylbl.setText("Select Day");
        daylbl.setForeground(themeColor);
        daylbl.setSize(daylbl.getPreferredSize().width, daylbl.getPreferredSize().height);
        daylbl.setLocation((panelWidth / 4) - (title.getWidth() / 2), 150);
        userPanel.add(daylbl);

        monthlbl.setFont(new Font("Arial", Font.BOLD, 16));
        monthlbl.setText("Select Month");
        monthlbl.setForeground(themeColor);
        monthlbl.setSize(monthlbl.getPreferredSize().width, monthlbl.getPreferredSize().height);
        monthlbl.setLocation((panelWidth / 4) - (title.getWidth() / 2), 200);
        userPanel.add(monthlbl);

        yearlbl.setFont(new Font("Arial", Font.BOLD, 16));
        yearlbl.setText("Select Year   ");
        yearlbl.setForeground(themeColor);
        yearlbl.setSize(yearlbl.getPreferredSize().width + 4, yearlbl.getPreferredSize().height);
        yearlbl.setLocation((panelWidth / 4) - (title.getWidth() / 2), 250);
        userPanel.add(yearlbl);

        timelbl.setFont(new Font("Arial", Font.BOLD, 16));
        timelbl.setText("Select Time   ");
        timelbl.setForeground(themeColor);
        timelbl.setSize(timelbl.getPreferredSize().width + 4, timelbl.getPreferredSize().height);
        timelbl.setLocation((panelWidth / 4) - (title.getWidth() / 2), 300);
        userPanel.add(timelbl);

        //TO ADD THE TEXT LISTS TO THE PANEL
        dayList.setLocation(panelWidth / 2, (int)daylbl.getLocation().getY());
        dayList.setSize((int)daylbl.getSize().getWidth() + 50, (int)daylbl.getSize().getHeight());
        dayList.setVisible(true);
        userPanel.add(dayList);

        monthList.setLocation((int)dayList.getLocation().getX(), (int)monthlbl.getLocation().getY());
        monthList.setSize(dayList.getSize());
        monthList.setVisible(true);
        userPanel.add(monthList);

        yearList.setLocation((int)dayList.getLocation().getX(), (int)yearlbl.getLocation().getY());
        yearList.setSize(dayList.getSize());
        yearList.setVisible(true);
        userPanel.add(yearList);

        timeList.setLocation((int)dayList.getLocation().getX(), (int)timelbl.getLocation().getY());
        timeList.setSize(dayList.getSize());
        timeList.setVisible(true);
        userPanel.add(timeList);

        //ADDS THE CONFIRM BUTTON TO REQUEST AN APPOINTMENT
        confirmBtn.setSize(120, 40);
        confirmBtn.setLocation(((int)daylbl.getLocation().getX() + ((((int)dayList.getLocation().getX()
                        + dayList.getWidth()) - (int)daylbl.getLocation().getX())) / 2),
                370);
        confirmBtn.setVisible(true);
        confirmBtn.setBackground(themeColor);
        confirmBtn.setText("Confirm");
        confirmBtn.setBorder(null);
        confirmBtn.setFocusable(false);
        userPanel.add(confirmBtn);

        addToComboBox();
        comboBoxAction();
        addDays();
        setConfirmBtn();
    }

    public void dateTodaySet() {
         String[] dateToday = todayDate();

        //TO SET THE VARIABLES FROM THE ARRAY THAT WE RECEIVED FROM THE INTERFACE
        int count = 0;
        while (true) {
            if (count == 0) {
                dayToday = Integer.parseInt(dateToday[0]);
                count++;
            }
            else if (count == 1) {
                monthToday = Integer.parseInt(dateToday[1]);
                count++;
            }
            else if (count == 2) {
                yearToday = Integer.parseInt(dateToday[2]);
                count++;
            }
            else if (count == 3) {
                break;
            }
        }
    }

    public void availableDate() {
        //TO GET THE VARIABLES AND SET THEM SOMEWHERE
        int finalDay = 0;
        int finalMonth = 0;
        int finalYear = 0;

        //TO STORE THE DATES THAT WE GET FROM THE INTERFACE
        String[] date = availableDates();
        dateTodaySet();

        //TO GET THE NUMBER OF DAYS THAT WILL BE SHOWN TO THE USER
        //TO SET THE VARIABLES FROM THE ARRAY THAT WE RECEIVED FROM THE INTERFACE
        int count = 0;
        while (true) {
            if (count == 0) {
                finalDay = Integer.parseInt(date[0]);
                count++;
            }
            else if (count == 1) {
                finalMonth = Integer.parseInt(date[1]);
                count++;
            }
            else if (count == 2) {
                finalYear = Integer.parseInt(date[2]);
                count++;
            }
            else if (count == 3) {
                break;
            }
        }

        if (finalMonth < monthToday) {
            finalMonth = finalMonth + 12;
        }

        for (int i = monthToday; i <= finalMonth; i++) {
            if (i > 12) {
                months.add(allMonths[i - 13]);
            }
            else {
                months.add(allMonths[i - 1]);
            }
        }

        if ((finalYear - yearToday) == 0) {
            year.add(String.valueOf(yearToday));
        }
        else {
            year.add(String.valueOf(yearToday));
            year.add(String.valueOf(yearToday + 1));
        }
    }

    public void addToComboBox() {
        availableDate();

        for (String eachMonth : months) {
            monthList.addItem(eachMonth);
        }
        for (String eachYear : year) {
            yearList.addItem(eachYear);
        }
    }

    //ADDS ALL THE DAYS AND SEES WHAT MONTH IS SELECTED AND SO ON
    public void addDays() {
        String monthSelected = (String) monthList.getSelectedItem();
        assert monthSelected != null;
        if (monthSelected.equals(allMonths[monthToday - 1])) {
            dayList.removeAllItems();
            for (int i = dayToday + 1; i <= 31; i++) {
                dayList.addItem(String.valueOf(i));
            }
        }
        else if (monthSelected.equals("January") || monthSelected.equals("March") ||
                monthSelected.equals("May") || monthSelected.equals("July") ||
                monthSelected.equals("August") || monthSelected.equals("October") ||
                monthSelected.equals("December")) {
            dayList.removeAllItems();
            for (int i = 1; i <= 31; i++) {

                dayList.addItem(String.valueOf(i));
            }
        }
        else {
            dayList.removeAllItems();
            for (int i = 1; i <= 30; i++) {

                dayList.addItem(String.valueOf(i));
            }
        }
    }

    public void comboBoxAction() {
        monthList.addActionListener(e -> {
            String monthSelected = (String) monthList.getSelectedItem();
            //TO VALIDATE THE YEAR BASED ON THE MONTH CHOSEN
            if (Objects.equals(monthSelected, "January") || Objects.equals(monthSelected, "February")
                    || Objects.equals(monthSelected, "March") ||
                    Objects.equals(monthSelected, "April") || Objects.equals(monthSelected, "May")) {
                yearList.removeAllItems();
                yearList.addItem(year.get(1));
            }
            else {
                yearList.removeAllItems();
                for (String eachYear : year) {
                    yearList.addItem(eachYear);
                }
            }

            addDays();
        });

        yearList.addActionListener(e -> {
            String yearSelected = (String) yearList.getSelectedItem();
            if (Objects.equals(yearSelected, String.valueOf(yearToday + 1))) {
                monthList.setSelectedItem("January");
            }
        });
    }

    public void setConfirmBtn() {
        confirmBtn.addActionListener(e -> {
            bookedDate = dayList.getSelectedItem() + "/" + monthList.getSelectedItem() + "/" + yearList.getSelectedItem();
            dateToday = dayToday + "/" + allMonths[monthToday - 1] + "/" + yearToday;
            timeBooked = String.valueOf(timeList.getSelectedItem());
            createAppointment(username, bookedDate, timeBooked, dateToday);

            JOptionPane.showMessageDialog(null, "Appointment Has Been Added, You Will Be Assigned a Doctor Soon",
                    "SUCCESS", JOptionPane.PLAIN_MESSAGE);
        });
    }
}