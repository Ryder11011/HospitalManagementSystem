package MainPage;
import txtFileEditor.UserTxt;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public abstract class ProfilePageGUI {
    //VARIABLES FOR THE GUI
    JPanel background = new JPanel();
    JPanel profilePanel = new JPanel();
    JLabel profilePicture = new JLabel();
    JLabel picture = new JLabel();
    Color themeColour = new Color(45, 211, 195);
    Timer profileTimer;
    Timer extendTimer;
    Timer reduceTimer;

    //THE LABELS
    JLabel name_lbl = new JLabel();
    JLabel email_lbl = new JLabel();
    JLabel phoneNumber_lbl = new JLabel();
    int gap = 18;

    //THE BUTTONS THAT ALLOWS THEM TO EDIT OR ENTER EDIT MODE
    JButton extendBtn = new JButton();
    JButton editName = new JButton();
    JButton editEmail = new JButton();
    JButton editPhoneNumber = new JButton();
    JButton confirm = new JButton();

    //WHERE THEY CAN EDIT FROM
    JTextField nameTxt = new JTextField();
    JTextField phoneNumberTxt = new JTextField();

    //VARIABLES FOR THE BACKEND FUNCTIONS
    String name = "Mapalo Likashi";
    String email = "Tp092356@mail.apu.edu.my";
    String phoneNumber = "Phone Number";
    boolean isExtended = false;
    boolean timerRunning = false;


    public JPanel basicGUI(int width, int height) {
        background.setSize(width, height);
        background.setLayout(null);
        background.setVisible(true);

        ImageIcon image = new ImageIcon("src/Pictures/background.jpg");
        picture.setSize(background.getWidth(), background.getHeight());
        picture.setIcon(image);
        picture.setLayout(null);
        picture.setLocation(0, 0);
        background.add(picture);

        addPanel();

        return background;
    }

    public void addPanel() {
        profilePanel.setLocation(100, 100);
        profilePanel.setBackground(new Color(29, 38, 59));
        profilePanel.setLayout(null);
        picture.add(profilePanel);

        profilePanelLoad();

        //ADDING THE EXTEND BUTTON
        ImageIcon icon = new ImageIcon("src/Pictures/pen2.png");
        extendBtn.setSize(35, 35);
        extendBtn.setLocation(0, 0);
        extendBtn.setIcon(icon);
        extendBtn.setBorder(null);
        extendBtn.setFocusable(false);
        extendBtn.setOpaque(false);
        extendBtn.setBackground(new Color(29, 38, 59));
        profilePanel.add(extendBtn);
        extendBtnFunc();
    }

    public void addLabels() {
        ImageIcon profilePic = new ImageIcon("src/Pictures/LargeProfile.png");
        profilePicture.setSize(130, 130);
        profilePicture.setIcon(profilePic);
        profilePicture.setLocation(70, (profilePanel.getHeight() / 2) - (130 / 2));
        profilePanel.add(profilePicture);

        name_lbl.setLocation(220, (int)profilePicture.getLocation().getY());
        name_lbl.setSize(700, 80);
        name_lbl.setFont(new Font("Arial", Font.BOLD, 70));
        name_lbl.setText(name);
        name_lbl.setForeground(Color.WHITE);
        profilePanel.add(name_lbl);

        email_lbl.setLocation(220, ((int)name_lbl.getLocation().getY() + name_lbl.getHeight() + 10));
        email_lbl.setSize(700, 25);
        email_lbl.setFont(new Font("Arial", Font.PLAIN, 16));
        email_lbl.setText(email);
        email_lbl.setForeground(Color.WHITE);
        profilePanel.add(email_lbl);

        phoneNumber_lbl.setLocation(220, ((int) email_lbl.getLocation().getY() + email_lbl.getHeight() + 10));
        phoneNumber_lbl.setSize(700, 25);
        phoneNumber_lbl.setFont(new Font("Arial", Font.PLAIN, 16));
        phoneNumber_lbl.setText(phoneNumber);
        profilePanel.add(phoneNumber_lbl);
        phoneNumber_lbl.setForeground(Color.WHITE);
        phoneNumber_lbl.setVisible(false);
    }

    public void addButtons() {
        ImageIcon icon = new ImageIcon("src/Pictures/pen2.png");
        editName.setSize(35, 35);
        editName.setLocation(profilePanel.getWidth() - 55, (int) name_lbl.getLocation().getY());
        editName.setIcon(icon);
        editName.setBorder(null);
        editName.setFocusable(false);
        editName.setOpaque(false);
        editName.setBackground(Color.LIGHT_GRAY);
        profilePanel.add(editName);

        editEmail.setSize(35, 35);
        editEmail.setLocation(profilePanel.getWidth() - 55, (int) email_lbl.getLocation().getY());
        editEmail.setIcon(icon);
        editEmail.setBorder(null);
        editEmail.setFocusable(false);
        editEmail.setOpaque(false);
        editEmail.setBackground(Color.LIGHT_GRAY);
        profilePanel.add(editEmail);

        editPhoneNumber.setSize(35, 35);
        editPhoneNumber.setLocation(profilePanel.getWidth() - 55, (int) phoneNumber_lbl.getLocation().getY());
        editPhoneNumber.setIcon(icon);
        editPhoneNumber.setBorder(null);
        editPhoneNumber.setFocusable(false);
        editPhoneNumber.setOpaque(false);
        editPhoneNumber.setBackground(Color.LIGHT_GRAY);
        profilePanel.add(editPhoneNumber);

        confirm.setSize(120, 40);
        confirm.setLocation(480, 480);
        confirm.setText("Confirm");
        confirm.setBackground(new Color(29, 38, 59));
        confirm.setForeground(Color.WHITE);
        confirm.setVisible(false);
        confirm.setFocusable(false);
        picture.add(confirm);

        buttonEvent();
        confirmBtnEvent();
    }

    public void addTextboxes() {
//        emailTxt.setLocation((int)email_lbl.getLocation().getX(), (int) email_lbl.getLocation().getY());
//        emailTxt.setSize(360, 30);
//        emailTxt.setFont(new Font("Arial", Font.PLAIN, 17));
//        emailTxt.setBorder(BorderFactory.createCompoundBorder(emailTxt.getBorder(),
//                new EmptyBorder(0, 10, 0, 0)));
//        profilePanel.add(emailTxt);
//        emailTxt.setVisible(false);

        nameTxt.setLocation((int)name_lbl.getLocation().getX(), (int) name_lbl.getLocation().getY());
        nameTxt.setSize(360, 30);
        nameTxt.setFont(new Font("Arial", Font.PLAIN, 17));
        nameTxt.setBorder(BorderFactory.createCompoundBorder(nameTxt.getBorder(),
                new EmptyBorder(0, 10, 0, 0)));
        profilePanel.add(nameTxt);
        nameTxt.setVisible(false);

        phoneNumberTxt.setLocation((int)phoneNumber_lbl.getLocation().getX(), (int) phoneNumber_lbl.getLocation().getY());
        phoneNumberTxt.setSize(360, 30);
        phoneNumberTxt.setFont(new Font("Arial", Font.PLAIN, 17));
        phoneNumberTxt.setBorder(BorderFactory.createCompoundBorder(phoneNumberTxt.getBorder(),
                new EmptyBorder(0, 10, 0, 0)));
        profilePanel.add(phoneNumberTxt);
        phoneNumberTxt.setVisible(false);
    }

    public void profilePanelLoad() {
        int maxWidth = 1000;
        profilePanel.setSize(0, 0);
        profileTimer = new Timer(1, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profilePanel.setSize(profilePanel.getWidth() + 4, profilePanel.getHeight() + 1);
                if (profilePanel.getWidth() == maxWidth) {
                    profileTimer.stop();
                    addLabels();
                    addButtons();
                    removeUI();
                    phoneNumber_lbl.setVisible(false);
                }
            }
        });
        profileTimer.start();
    }

    public void panelExtend() {
        Font defaultFont = new Font("Arial", Font.PLAIN, 16);
        name_lbl.setFont(defaultFont);
        name_lbl.setSize(email_lbl.getWidth(), email_lbl.getHeight());
        name_lbl.setLocation((int) profilePicture.getLocation().getX(), (int) profilePicture.getLocation().getY() +
                profilePicture.getHeight() + (gap));

        email_lbl.setLocation((int) profilePicture.getLocation().getX(), (int) name_lbl.getLocation().getY() +
                name_lbl.getHeight() + (gap));

        phoneNumber_lbl.setLocation((int) profilePicture.getLocation().getX(), ((int) email_lbl.getLocation().getY() -
                (int) name_lbl.getLocation().getY()) + (int) email_lbl.getLocation().getY());
        editEmail.setVisible(true);
        editName.setVisible(true);
        editPhoneNumber.setVisible(true);
        phoneNumber_lbl.setVisible(true);
    }

    public void panelReduceRT() {
        int finalPanelHeight = 250;
        timerRunning = true;
        reduceTimer = new Timer(1, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profilePanel.setSize(profilePanel.getWidth(), profilePanel.getHeight() - 1);
                removeUI();
                if (profilePanel.getHeight() == finalPanelHeight) {
                    timerRunning = false;
                    reduceTimer.stop();
                    addLabels();
                }
            }
        });

        reduceTimer.start();
    }

    public void extendBtnFunc() {

        extendBtn.addActionListener(e -> {
            if (!isExtended && !timerRunning) {
                panelExtendRT();
                isExtended = true;
            }
            else if (timerRunning) {
                timerRunning = true;
            }
            else {
                panelReduceRT();
                isExtended = false;
            }
        });
    }

    public void panelExtendRT() {
        int finalProfileLocation = (profilePanel.getWidth() / 2) - (profilePicture.getWidth() / 2);
        int finalPanelHeight = profilePanel.getHeight() + 100;
        timerRunning = true;

        extendTimer = new Timer(1, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int newHeight = profilePanel.getHeight() + 1;
                profilePanel.setSize(profilePanel.getWidth(), newHeight);
                if (profilePanel.getHeight() == finalPanelHeight){
                    extendTimer.stop();
                    timerRunning = false;
                    panelExtend();
                    profilePicture.setLocation(finalProfileLocation, (int) profilePicture.getLocation().getY() - 50);
                    addButtons();
                    addTextboxes();
                }
            }
        });
        extendTimer.start();
    }

    public void removeUI() {
        editEmail.setVisible(false);
        editName.setVisible(false);
        editPhoneNumber.setVisible(false);
        phoneNumber_lbl.setVisible(false);
        nameTxt.setVisible(false);
//        emailTxt.setVisible(false);
        phoneNumberTxt.setVisible(false);
        confirm.setVisible(false);

        email_lbl.setVisible(true);
        name_lbl.setVisible(true);
        phoneNumber_lbl.setVisible(true);
    }

    public void buttonEvent() {
        editEmail.addActionListener(e -> {
//            emailTxt.setVisible(true);
            //email_lbl.setVisible(false);
            //confirm.setVisible(true);
        });

        editName.addActionListener(e -> {
            nameTxt.setVisible(true);
            name_lbl.setVisible(false);
            confirm.setVisible(true);
        });

        editPhoneNumber.addActionListener(e -> {
            phoneNumberTxt.setVisible(true);
            phoneNumber_lbl.setVisible(false);
            confirm.setVisible(true);
        });
    }

    //TO REFRESH
    public void refresh() {
        UserTxt txt = new UserTxt(email_lbl.getText());
        name = txt.getName();
        phoneNumber = txt.getPhoneNumber();
        name_lbl.setText(name);
        phoneNumber_lbl.setText(phoneNumber);
    }

    public void confirmBtnEvent() {
        confirm.addActionListener(e -> {
            confirmBtn();
        });
    }
    public abstract void confirmBtn();
}
