package Customer;
import txtFileEditor.AppointmentEditor;
import txtFileEditor.FeedbackTxt;
import txtFileEditor.UserTxt;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

public class FeedBackPage implements AppointmentEditor, FeedbackTxt {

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

    //LABELS FOR THE INTERACTIVE STUFF
    JLabel doctorLbl = new JLabel();
    JLabel ratingLbl = new JLabel();
    JLabel reviewLbl = new JLabel();

    //TO ADD STUFF TO THE BOXES
    String[] totalRatings = {"1", "2", "3", "4", "5"};
    ArrayList<String> doctorList = new ArrayList<>();

    //FOR THE USER INPUT
    JComboBox<String> doctorBox = new JComboBox<>();
    JTextArea reviewField = new JTextArea();
    JComboBox<String> ratingBox = new JComboBox<>(totalRatings);
    JButton confirmBtn = new JButton();

    public FeedBackPage(String Username) {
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
        userPanel.setLayout(null);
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
                }
            }
        });
        guiAppear.start();
        return backPanel;
    }

    public void addUI(int width, int height) {
        //TO MAKE SURE THE LABELS ARE WHERE THEY ARE SUPPOSED TO BE
        doctorLbl.setFont(new Font("Arial", Font.BOLD, 16));
        doctorLbl.setText("Select Doctor");
        doctorLbl.setForeground(themeColor);
        doctorLbl.setSize(doctorLbl.getPreferredSize().width, doctorLbl.getPreferredSize().height);
        doctorLbl.setLocation((width / 4) - (doctorLbl.getWidth() / 2), 150);
        userPanel.add(doctorLbl);

        ratingLbl.setFont(new Font("Arial", Font.BOLD, 16));
        ratingLbl.setText("Select Rating");
        ratingLbl.setForeground(themeColor);
        ratingLbl.setSize(ratingLbl.getPreferredSize().width, ratingLbl.getPreferredSize().height);
        ratingLbl.setLocation((width / 4) - (ratingLbl.getWidth() / 2), 200);
        userPanel.add(ratingLbl);

        reviewLbl.setFont(new Font("Arial", Font.BOLD, 16));
        reviewLbl.setText("Give a Review");
        reviewLbl.setForeground(themeColor);
        reviewLbl.setSize(reviewLbl.getPreferredSize().width, reviewLbl.getPreferredSize().height);
        reviewLbl.setLocation((width / 4) - (reviewLbl.getWidth() / 2), 250);
        userPanel.add(reviewLbl);

        //TO ADD THE COMPONENTS FOR THE USER INPUTS
        doctorBox.setSize(doctorLbl.getWidth() + 100, doctorLbl.getHeight() + 6);
        doctorBox.setLocation((width / 2) - (doctorLbl.getWidth() / 2), (int)doctorLbl.getLocation().getY());
        doctorBox.setVisible(true);
        doctorBox.setBorder(null);
        userPanel.add(doctorBox);

        ratingBox.setSize(ratingLbl.getWidth(), ratingLbl.getHeight());
        ratingBox.setLocation((width / 2) - (doctorLbl.getWidth() / 2), (int)ratingLbl.getLocation().getY());
        ratingBox.setVisible(true);
        ratingBox.setBorder(null);
        userPanel.add(ratingBox);

        reviewField.setSize((int)doctorBox.getLocation().getX() + doctorBox.getWidth(), 150);
        reviewField.setLocation((int)reviewLbl.getLocation().getX(), (int)reviewLbl.getLocation().getY() + 30);
        reviewField.setBorder(null);
        reviewField.setVisible(true);
        reviewField.setLineWrap(true);
        reviewField.setWrapStyleWord(true);
        userPanel.add(reviewField);

        confirmBtn.setSize(120, 40);
        confirmBtn.setLocation((userPanel.getWidth() / 2) - (confirmBtn.getWidth() / 2), 500);
        confirmBtn.setVisible(true);
        confirmBtn.setBackground(themeColor);
        confirmBtn.setText("Confirm");
        confirmBtn.setBorder(null);
        confirmBtn.setFocusable(false);
        userPanel.add(confirmBtn);

        updateDoctorList();
        removeUI();
        confirmBtn.addActionListener(e -> {
            confirmBtnFunction();
        });
    }

    public void removeUI() {
        if (doctorList.isEmpty()) {
            userPanel.removeAll();
            userPanel.revalidate();
            userPanel.repaint();

            doctorLbl.setFont(new Font("Arial", Font.BOLD, 16));
            doctorLbl.setText("No Data");
            doctorLbl.setForeground(themeColor);
            doctorLbl.setSize(doctorLbl.getPreferredSize().width, doctorLbl.getPreferredSize().height);
            doctorLbl.setLocation((userPanel.getWidth() / 2) - (doctorLbl.getWidth() / 2), 150);
            userPanel.add(doctorLbl);
        }
    }

    public void updateDoctorList() {
        ArrayList<String> appointmentList = getCustomerInfo(username);
        for (String appointments : appointmentList) {
            String[] individualDetails = appointments.split(",");
            if (!Objects.equals(individualDetails[5], "NULL")) {
                UserTxt userTxt = new UserTxt(individualDetails[5]);
                String name = userTxt.getName();
                doctorList.add(individualDetails[5] + "," + name);
                doctorBox.addItem(name);
            }
        }
    }

    public void confirmBtnFunction() {
        String txtAdd = "";
        for (String items : doctorList) {
            String[] stuff = items.split(",");
            if (stuff[1].equals(doctorBox.getSelectedItem())) {
                txtAdd = stuff[0] + "," + stuff[1];
            }
        }

        String[] checkReview = reviewField.getText().split(",");
        if (checkReview.length == 1) {
            addFeedback(username + "," + txtAdd+ "," + reviewField.getText() + "," + ratingBox.getSelectedItem());
        }
        else {
            JOptionPane.showMessageDialog(null, "An error occured with your review, try rewriting the review without commas",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }


    }

}
