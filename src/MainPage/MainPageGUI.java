package MainPage;
import Customer.RequestAppointmentGUI;
import Login.LoginForm;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public abstract class MainPageGUI {
    //THESE ARE THE GENERAL UI ELEMENTS, SHOULD MOSTLY BE ACCESSED BY THE ONE DOING THE MAIN PAGE
    public JFrame mainFrame = new JFrame();
    //JPanel topPanel = new JPanel();
    public JPanel sidePanel = new JPanel();
    JButton extendBtn = new JButton();
    //JButton closeBtn = new JButton();
    JButton editProfile = new JButton();
    public JLabel profileName = new JLabel();
    JLabel profilePic = new JLabel();
    public JButton logOutBtn = new JButton();
    public JLabel mainPanel = new JLabel();
    Timer sideBarReduce;
    Timer sideBarIncrease;
    public String userEmail;
    public String name;
    public JPanel addPanel = null;

    //THESE ARE ELEMENTS OF THE UI THAT SHOULD CAN BE USED BY EVERYONE ELSE
    public JButton button1 = new JButton();
    public JButton button2 = new JButton();
    public JButton button3 = new JButton();
    public JButton button4 = new JButton();
    public JButton button5 = new JButton();

    //JUST FOR FUN
    public boolean active = false;

    //THIS FUNCTION IS FOR ADDING THE UI ELEMENTS INTO THE MAIN FORM. THE BUTTONS, LABELS AND ETC
    public void mainGUI() {
        //THE ONES BELOW ARE ELEMENTS THAT DO NOT NEED TO BE UPDATED OVERTIME BY OTHER MEMBERS
        mainFrame.setUndecorated(true);
        mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        mainFrame.setSize(1920, 1080);
        mainFrame.setExtendedState(Frame.MAXIMIZED_BOTH);
        mainFrame.setLayout(null);
        mainFrame.setBackground(Color.CYAN);
        mainFrame.setVisible(true);

//        topPanel.setLocation(0, 0);
//        topPanel.setSize(mainFrame.getWidth(), 35);
//        topPanel.setLayout(null);
//        topPanel.setBackground(Color.BLACK);
//        mainFrame.add(topPanel);

        sidePanel.setSize(40, mainFrame.getContentPane().getHeight());
        sidePanel.setLocation(0, 0);
        sidePanel.setBackground(new Color(29, 38, 59));
        sidePanel.setLayout(null);
        mainFrame.add(sidePanel);

        extendBtn.setSize(35, 35);
        extendBtn.setLocation(0, 0);
        extendBtn.setBorder(null);
        extendBtn.setBackground(new Color(29, 38, 59));
        sidePanel.add(extendBtn);
        ImageIcon extendIcon = new ImageIcon("src/Pictures/extend.png");
        extendBtn.setIcon(extendIcon);
        extendBtn.setFocusPainted(false);
        extendBtn.setOpaque(false);
        extendBtn.setContentAreaFilled(false);
        extendBtn.setVisible(true);
        extendBtnFunction();

        logOutBtn.setSize(400, 35);
        logOutBtn.setLocation(0, mainFrame.getHeight() - logOutBtn.getHeight());
        logOutBtn.setBorder(null);
        logOutBtn.setFont(new Font("TimesNewRoman", Font.BOLD, 16));
        logOutBtn.setForeground(Color.WHITE);
        ImageIcon logoutIcon = new ImageIcon("src/Pictures/logout.png");
        logOutBtn.setIcon(logoutIcon);
        logOutBtn.setVisible(true);
        logOutBtn.setFocusable(false);
        logOutBtn.setBackground(new Color(29, 38, 59));
        logOutBtn.setHorizontalTextPosition(SwingConstants.RIGHT);
        logOutBtn.setHorizontalAlignment(SwingConstants.LEFT);
        FontMetrics fontInfo1 = logOutBtn.getFontMetrics(new Font("TimesNewRoman", Font.BOLD, 16));
        logOutBtn.setIconTextGap(((400 / 2) - 32) - (fontInfo1.stringWidth("Logout") / 2));
        sidePanel.add(logOutBtn);
        logout();

        mainPanel.setLocation(40, 0);
        mainPanel.setSize((mainFrame.getWidth() - sidePanel.getWidth()), mainFrame.getHeight());
        mainPanel.setLayout(null);
        mainPanel.setVisible(true);
        mainFrame.add(mainPanel);
        ImageIcon image = new ImageIcon("src/Pictures/background.jpg");
        mainPanel.setIcon(image);

//        ImageIcon closeIcon = new ImageIcon("src/Pictures/close.png");
//        closeBtn.setSize(29, 29);
//        closeBtn.setBackground(Color.WHITE);
//        closeBtn.setLocation(mainFrame.getWidth() - 32,0);
//        closeBtn.setBorder(null);
//        closeBtn.setIcon(closeIcon);
//        closeBtn.setFocusPainted(false);
//        closeBtn.setOpaque(false);
//        closeBtn.setContentAreaFilled(false);
//        mainPanel.add(closeBtn);
//        closeBtn.addActionListener(e -> System.exit(1));

        editProfile.setSize(32, 32);
        editProfile.setLocation(((400 / 2) - (96 / 2)) + 95, 60);
        ImageIcon editPic = new ImageIcon("src/Pictures/pen2.png");
        editProfile.setIcon(editPic);
        editProfile.setFocusable(false);
        editProfile.setBorder(null);
        editProfile.setBackground(new Color(29, 38, 59));
        sidePanel.add(editProfile);
        editProfile.setVisible(false);


        //THE BELOW ARE ELEMENTS THAT CAN BE UPDATED BY THE OTHER MEMBERS OF THE GROUP
        button1.setSize(400, 35);
        button1.setLocation(0, (mainFrame.getHeight() / 2) - (button1.getHeight() * 2));
        button1.setBorder(null);
        button1.setBackground(new Color(29, 38, 59));
        button1.setText("Button1");
        button1.setFont(new Font("TimesNewRoman", Font.BOLD, 16));
        button1.setForeground(Color.WHITE);
        button1.setFocusable(false);
        button2.setSize(400, 35);
        button2.setLocation(0, (mainFrame.getHeight() / 2) - (button1.getHeight()));
        button2.setBorder(null);
        button2.setBackground(new Color(29, 38, 59));
        button2.setText("button2");
        button2.setFont(new Font("TimesNewRoman", Font.BOLD, 16));
        button2.setForeground(Color.WHITE);
        button2.setFocusable(false);
        button3.setSize(400, 35);
        button3.setLocation(0, (mainFrame.getHeight() / 2));
        button3.setBorder(null);
        button3.setBackground(new Color(29, 38, 59));
        button3.setText("button3");
        button3.setFont(new Font("TimesNewRoman", Font.BOLD, 16));
        button3.setForeground(Color.WHITE);
        button3.setFocusable(false);
        button4.setSize(400, 35);
        button4.setLocation(0, (mainFrame.getHeight() / 2) + (button1.getHeight()));
        button4.setBorder(null);
        button4.setBackground(new Color(29, 38, 59));
        button4.setText("button4");
        button4.setFont(new Font("TimesNewRoman", Font.BOLD, 16));
        button4.setForeground(Color.WHITE);
        button4.setFocusable(false);
        sidePanel.add(button1);
        sidePanel.add(button2);
        sidePanel.add(button3);
        sidePanel.add(button4);

        viewProfile();

        //THE BUTTON FUNCTIONS
        button1.addActionListener(e -> {
            if (!active) {
                mainPanel.revalidate();
                mainPanel.repaint();

                button1Functions();
                active = true;
            }
            else {
                mainPanel.remove(addPanel);
                mainPanel.revalidate();
                mainPanel.repaint();
                addPanel = null;
                active = false;
            }
        });
        button2.addActionListener(e -> {
            if (!active) {
                mainPanel.revalidate();
                mainPanel.repaint();

                button2Functions();
                active = true;
            }
            else {
                mainPanel.remove(addPanel);
                mainPanel.revalidate();
                mainPanel.repaint();
                addPanel = null;
                active = false;
            }
        });
        button3.addActionListener(e -> {
            if (!active) {
                mainPanel.revalidate();
                mainPanel.repaint();

                button3Functions();
                active = true;
            }
            else {
                mainPanel.remove(addPanel);
                mainPanel.revalidate();
                mainPanel.repaint();
                addPanel = null;
                active = false;
            }
        });
        button4.addActionListener(e -> {
            if (!active) {
                mainPanel.revalidate();
                mainPanel.repaint();

                button4Functions();
                active = true;
            }
            else {
                mainPanel.remove(addPanel);
                mainPanel.revalidate();
                mainPanel.repaint();
                addPanel = null;
                active = false;
            }
        });
    }

    public void setSideBarReduce() {
         sideBarReduce = new Timer(1, new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 int newWidth = sidePanel.getWidth();
                 int newMainPanelWidth = mainPanel.getWidth();
                 newWidth -= 1;
                 newMainPanelWidth += 1;
                 sidePanel.setSize(newWidth, mainFrame.getContentPane().getHeight());
                 mainPanel.setSize(newMainPanelWidth, mainPanel.getHeight());
                 mainPanel.setLocation(sidePanel.getWidth(), (int) mainPanel.getLocation().getY());
                 gettingVisible();
                 if (newWidth == 40) {
                     sideBarReduce.stop();
                 }
             }
         });
         sideBarReduce.start();
    }

    public void setSideBarIncrease() {
        sideBarIncrease = new Timer(1, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int newWidth = sidePanel.getWidth();
                int newMainPanelWidth = mainPanel.getWidth();
                newWidth += 1;
                newMainPanelWidth -= 1;
                sidePanel.setSize(newWidth, mainFrame.getContentPane().getHeight());
                mainPanel.setSize(newMainPanelWidth, mainPanel.getHeight());
                mainPanel.setLocation(sidePanel.getWidth(), (int) mainPanel.getLocation().getY());
                gettingVisible();
                if (newWidth == 400) {
                    sideBarIncrease.stop();
                }
            }
        });
        sideBarIncrease.start();
    }

    public void extendBtnFunction() {
        extendBtn.addActionListener(e -> {
            if (sidePanel.getWidth() == 400) {
                setSideBarReduce();
            }
            else if (sidePanel.getWidth() == 40) {
                setSideBarIncrease();
            }
        });
    }

    public void logout() {
        logOutBtn.addActionListener(e -> {
            LoginForm login = new LoginForm();
            login.getLogin();
            mainFrame.setVisible(false);
        });
    }

    public void viewProfile() {
        editProfile.addActionListener(e -> {
            if (!active) {
                mainPanel.repaint();
                mainPanel.revalidate();
                ProfilePage profile = new ProfilePage(userEmail);
                addPanel = profile.basicGUI(mainFrame.getWidth(), mainFrame.getHeight());
                addPanel.setVisible(true);
                mainPanel.add(addPanel);
                mainPanel.revalidate();
                mainPanel.repaint();
                active = true;
            }
            else {
                mainPanel.remove(addPanel);
                mainPanel.revalidate();
                mainPanel.repaint();
                addPanel = null;
                active = false;
            }
        });
    }

    public void gettingVisible() {
        if (sidePanel.getWidth() == 400) {
            ImageIcon image = new ImageIcon("src/Pictures/icon.png");
            profilePic = new JLabel();
            profilePic.setIcon(image);
            profilePic.setSize(96, 96);
            profilePic.setLocation((400 / 2) - (96 / 2), 60);
            profilePic.setVisible(true);
            sidePanel.add(profilePic);

            profileName.setText(userEmail);
            FontMetrics fontInfo = profileName.getFontMetrics(new Font("TimesNewRoman", Font.BOLD, 16));
            profileName.setSize(fontInfo.stringWidth(userEmail), 20);
            profileName.setFont(new Font("TimesNewRoman", Font.BOLD, 16));
            profileName.setLocation((400 / 2) - (profileName.getWidth() / 2), 180);
            profileName.setForeground(new Color(45, 211, 195));
            sidePanel.add(profileName);
            profileName.setVisible(true);
            profileName.setOpaque(false);

            logOutBtn.setText("Logout");
            editProfile.setVisible(true);
        }
        else {
            profilePic.setVisible(false);
            profileName.setVisible(false);
            editProfile.setVisible(false);
            logOutBtn.setText("");
        }
    }




    //FUNCTIONS THAT CAN BE EDITED IN THEIR RESPECTIVE CLASSES
    public abstract void button1Functions();
    public abstract void button2Functions();
    public abstract void button3Functions();
    public abstract void button4Functions();

}
