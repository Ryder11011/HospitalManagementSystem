package Customer;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

import txtFileEditor.*;

public class appMoney implements appMoneyUpdate {

    //COLOURS AND STUFF
    Color themeColor = new Color(45, 211, 195);
    Color darkTheme = new Color(29, 38, 59);

    //STUFF FOR THE BACKGROUND
    JPanel backPanel = new JPanel();
    JLabel background = new JLabel();
    JPanel userPanel = new JPanel();

    //FOR USER INPUT
    JTextField accountNumber = new JTextField();
    JTextField expiryDate = new JTextField();
    JTextField amountTopUp = new JTextField();

    JLabel labelAcc = new JLabel();
    JLabel labelExp = new JLabel();
    JLabel labelTopUp = new JLabel();


    //TIMER FOR A SWIFT ANIMATION
    Timer guiAppear;

    //USERNAME TO KNOW WHO IT IS
    String username;

    public appMoney(String Username) {
        username = Username;
    }

    //TO ADD THE UI
    public JPanel appMoneyGUI(int width, int height) {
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
        userPanel.setLayout(null);
        background.add(userPanel);

        int maxHeight = 500;
        userPanel.setSize(0,0);
        guiAppear = new Timer(1, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                userPanel.setSize(userPanel.getWidth() + 5, userPanel.getHeight() + 5);
                userPanel.setLocation((backPanel.getWidth() / 2) - (userPanel.getWidth() / 2),
                        (backPanel.getHeight() / 2) - (userPanel.getHeight() / 2));
                userPanel.setBackground(darkTheme);
                if (userPanel.getHeight() == maxHeight) {
                    guiAppear.stop();

                    //TO ADD THE REST OF THE UI TO THE PANEL
                    addUI();
                }
            }
        });
        guiAppear.start();


        return backPanel;
    }

    public void addUI() {

        //ADDING LABELS
        JLabel label1 = new JLabel();
        JLabel amount = new JLabel();
        JButton topUp = new JButton();
        JButton transactionBtn = new JButton();

        String amountString = getAmount(username);

        //ADD THE LABELS
        amount.setText(amountString);
        amount.setFont(new Font("Arial", Font.BOLD, 50));
        amount.setSize(amount.getPreferredSize().width, 100);
        amount.setLocation((userPanel.getWidth() / 2) - (amount.getWidth() / 2), 100);
        amount.setForeground(themeColor);
        userPanel.add(amount);

        label1.setText("Amount Currently: ");
        label1.setSize(label1.getPreferredSize().width, 20);
        label1.setLocation((userPanel.getWidth() / 2) - (label1.getWidth() / 2), (int)amount.getLocation().getY() - 4);
        label1.setForeground(Color.WHITE);
        userPanel.add(label1);


        //ADD BUTTON
        //ADDS THE CONFIRM BUTTON TO REQUEST AN APPOINTMENT
        topUp.setSize(120, 40);
        topUp.setLocation((userPanel.getWidth() / 4) - (topUp.getWidth() / 2), 400);
        topUp.setVisible(true);
        topUp.setBackground(themeColor);
        topUp.setText("Top Up");
        topUp.setBorder(null);
        topUp.setFocusable(false);
        userPanel.add(topUp);

        //ADDS TRANSACTION BUTTON
        transactionBtn.setSize(120, 40);
        transactionBtn.setLocation(((userPanel.getWidth() * 3) / 4) - (transactionBtn.getWidth() / 2), 400);
        transactionBtn.setVisible(true);
        transactionBtn.setBackground(themeColor);
        transactionBtn.setText("Transactions");
        transactionBtn.setBorder(null);
        transactionBtn.setFocusable(false);
        userPanel.add(transactionBtn);

        topUp.addActionListener(e -> confirmFunction());
        transactionBtn.addActionListener(e -> transactionFunction());
    }

    public void addTopUp() {
        //ADDS LABELS TO THE PANEL AGAIN
        labelTopUp.setText("Enter Amount: ");
        labelTopUp.setFont(new Font("Arial", Font.BOLD, 16));
        labelTopUp.setSize(300, 20);
        labelTopUp.setLocation(50, 50);
        userPanel.add(labelTopUp);

        //ADDS THE BUTTON TO THE PANEL
        JButton topUp = new JButton();
        topUp.setSize(120, 40);
        topUp.setLocation((userPanel.getWidth() / 2) - (topUp.getWidth() / 2), 400);
        topUp.setVisible(true);
        topUp.setBackground(themeColor);
        topUp.setText("Top Up");
        topUp.setBorder(null);
        topUp.setFocusable(false);
        userPanel.add(topUp);

        //ADDS THE TEXTFIELD
        amountTopUp.setSize(120, 20);
        amountTopUp.setLocation(220, (int)labelTopUp.getLocation().getY());
        amountTopUp.setBorder(null);
        userPanel.add(amountTopUp);


        topUp.addActionListener(e -> {
            topUp(amountTopUp.getText());
        });

    }

    public void confirmFunction() {
        userPanel.removeAll();
        userPanel.repaint();
        userPanel.revalidate();

        addTopUp();
    }

    public void transactionFunction() {
        userPanel.removeAll();
        userPanel.repaint();
        userPanel.revalidate();

        transactionHistory(userPanel.getWidth(), userPanel.getHeight());
    }

    public void transactionHistory(int width, int height) {
        //PANEL WHERE MINI PANELS WILL APPEAR
        JPanel userPanel2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        userPanel2.setBackground(darkTheme);

        //TO MAKE IT SCROLLABLE INCASE ITS FILLED
        JScrollPane scrollPanel = new JScrollPane(userPanel2,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPanel.setPreferredSize(new Dimension(width, height - 300));
        scrollPanel.getVerticalScrollBar().setBackground(darkTheme);
        scrollPanel.getVerticalScrollBar().setForeground(themeColor);
        userPanel.setLayout(new BorderLayout());
        userPanel.add(scrollPanel, BorderLayout.CENTER);

        //TO GET THE DETAILS FROOM RECIEPT TXT
        ReceiptTxt receiptTxt = new ReceiptTxt(username);
        ArrayList<String> allPayments = receiptTxt.getIndividualDetails();

        if (allPayments.isEmpty()) {
            JLabel amount = new JLabel("You Don't Have any Transactions");
            amount.setFont(new Font("Arial", Font.BOLD, 25));
            amount.setForeground(themeColor);
            userPanel2.add(amount);
        }
        else {
            int size = 0;
            for (String Appointments : allPayments) {
                String[] appointmentDetails = Appointments.split(",");

                String doctorName = "Doctor not Assigned Yet";
                if (!Objects.equals(appointmentDetails[2], "NULL")) {
                    UserTxt getName = new UserTxt(appointmentDetails[2]);
                    doctorName = getName.getName();
                }

                JPanel newPanel = new JPanel();
                newPanel.setLayout(null);
                newPanel.setBackground(themeColor);
                newPanel.setPreferredSize(new Dimension(width - 40, 100));

                JLabel amountLbl = new JLabel();
                JLabel dateBookedLbl = new JLabel();
                JLabel doctorAssignedLbl = new JLabel();

                amountLbl.setText("Amount : " + appointmentDetails[3]);
                amountLbl.setFont(new Font("Arial", Font.BOLD, 16));
                amountLbl.setSize(width - 40, 15);
                amountLbl.setVisible(true);
                amountLbl.setBackground(darkTheme);
                amountLbl.setLocation(10, 20);
                newPanel.add(amountLbl);

                dateBookedLbl.setText("Date Of Transaction : " + appointmentDetails[4]);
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

                userPanel2.add(newPanel);
                size = size + 110;
            }
            userPanel2.setPreferredSize(new Dimension(width - 40, size));
        }

        userPanel2.revalidate();
        userPanel2.repaint();
    }



    public void topUp(String amount) {
        addMoney(amount, username);

        userPanel.removeAll();
        userPanel.repaint();
        userPanel.revalidate();
        addUI();
    }

}
