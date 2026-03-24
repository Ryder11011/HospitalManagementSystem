package Login;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

//THIS CLASS IS FOR THE FRONTEND GUI FOR THE LOGIN PAGE
public abstract class Login_gui {

    //DECLARED OUTSIDE METHODS BECAUSE THESE WILL BE USED THROUGHOUT OTHER SUB CLASSES AS WELL
    JFrame login_frame = new JFrame();
    JLabel background;
    JPanel contentPanel = new JPanel();
    JTextField email_txt = new JTextField();
    JPasswordField password_txt = new JPasswordField();
    JButton login_btn = new JButton();
    JButton signin_btn = new JButton();
    Color themeColour = new Color(45, 211, 195);
    int frameHeight;
    int frameWidth;
    int panelHeight = 600;
    int panelWidth = 500;

    //ADDS USER INTERFACE AND SO ON
    public void adding_UI() {
        //USERNAME SECTION
        JLabel username_lbl = new JLabel();
        email_txt.setBounds((panelWidth / 2) - 180, 210, 360, 30);
        email_txt.setBorder(null);
        email_txt.setFont(new Font("Arial", Font.PLAIN, 17));
        email_txt.setBorder(BorderFactory.createCompoundBorder(email_txt.getBorder(),
                new EmptyBorder(0, 10, 0, 0)));
        username_lbl.setVisible(true);
        email_txt.setVisible(true);
        username_lbl.setOpaque(false);
        username_lbl.setText("Email: ");
        username_lbl.setForeground(themeColour);
        username_lbl.setFont(new Font("Arial", Font.BOLD, 16));
        username_lbl.setSize(100, 30);
        username_lbl.setLocation((panelWidth / 2) - 180, 180);
        contentPanel.add(username_lbl);
        contentPanel.add(email_txt);

        //PASSWORD SECTION
        JLabel password_lbl = new JLabel();
        password_txt.setBounds((panelWidth / 2) - 180, 310, 360, 30);
        password_txt.setFont(new Font("Arial", Font.BOLD, 17));
        password_txt.setBorder(null);
        password_txt.setBorder(BorderFactory.createCompoundBorder(password_txt.getBorder(),
                new EmptyBorder(0, 10, 0, 0)));
        password_lbl.setOpaque(false);
        password_lbl.setText("Password: ");
        password_lbl.setForeground(themeColour);
        password_lbl.setFont(new Font("Arial", Font.BOLD, 16));
        password_lbl.setBounds((panelWidth / 2) - 180, 280, 100, 30);
        contentPanel.add(password_lbl);
        contentPanel.add(password_txt);

        //LOG IN BUTTON
        login_btn.setBounds((panelWidth / 2) - 60, 420, 120, 40);
        login_btn.setBorder(null);
        login_btn.setBackground(themeColour);
        login_btn.setText("LOGIN");
        login_btn.setFocusable(false);
        contentPanel.add(login_btn);
        loginBtnFunctions();

        //ASKING FOR SIGN IN SECTION
        JLabel signin_lbl = new JLabel();
        signin_lbl.setText("Do not have an account? ");
        signin_lbl.setFont(new Font("Arial", Font.PLAIN, 12));
        signin_lbl.setOpaque(false);
        signin_lbl.setForeground(themeColour);
        signin_lbl.setBounds(150, 450, 150, 100);
        contentPanel.add(signin_lbl);


        //SIGN IN
        signin_btn.setHorizontalAlignment(SwingConstants.LEFT);
        signin_btn.setBackground(new Color(29, 38, 59));
        signin_btn.setText("REGISTER");
        signin_btn.setFont(new Font("Arial", Font.BOLD, 13));
        signin_btn.setForeground(themeColour);
        signin_btn.setFocusable(false);
        signin_btn.setBorder(null);
        signin_btn.setBounds(290, 480, 70, 40);
        signInBtnFunctions();
        contentPanel.add(signin_btn);
    }

    //THE BORDERS AND THE WIDTHS OF THE CENTER PANELS
    public void basic_gui() {
        //MAKING THE FRAME
        login_frame.setSize(1920, 1080);
        login_frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        login_frame.setLayout(null);
        login_frame.setVisible(true);
        frameHeight = login_frame.getContentPane().getHeight();
        frameWidth = login_frame.getContentPane().getWidth();

        //ADDING THE BACKGROUND
        ImageIcon img = new ImageIcon("src/Pictures/background.jpg");
        background = new JLabel(img);
        background.setSize(frameWidth, frameHeight);
        background.setLocation(0, 0);
        background.setIcon(img);
        background.setLayout(null);
        login_frame.setContentPane(background);

        //CREATING MIDDLE PANEL
        contentPanel.setLayout(null);
        contentPanel.setBackground(new Color(29, 38, 59));
        contentPanel.setSize(panelWidth, panelHeight);
        contentPanel.setLocation((frameWidth / 2) - (contentPanel.getWidth() / 2) ,(frameHeight / 2) - (contentPanel.getHeight() / 2));
        background.add(contentPanel);
    }

    //ADDING THE PROFILE ICON ON TOP
    public void profile_image() {
        ImageIcon image = new ImageIcon("src/Pictures/icon.png");
        JLabel pic = new JLabel();
        pic.setIcon(image);
        pic.setBounds((panelWidth / 2) - (96 / 2), 30, 96, 96);
        contentPanel.add(pic);
    }

    //THE TITLE OF THE GENERAL CLASSES
    public void title(int x_value, int y_value, String name) {
        //TAB SECTION
        JLabel logIn_lbl = new JLabel();
        logIn_lbl.setText(name);
        logIn_lbl.setForeground(themeColour);
        logIn_lbl.setFont(new Font("Arial", Font.BOLD, 20));
        logIn_lbl.setBounds(x_value , y_value, 100, 100);
        contentPanel.add(logIn_lbl);
    }

    //TO CALL IN THE LOGIN FORM
    public void getLogin() {
        basic_gui();
        adding_UI();
        title((panelWidth / 2) - 31, 100, "LOGIN");
        profile_image();

        //MAXIMIZE THE FORM TO AVOID ANY BOOT UP GLITCHES
        login_frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    //FUNCTION FOR BUTTONS ARE DEFINED HERE AND CAN BE OVERRIDEN IN OTHER CLASSES TO MAKE IT EASIER TO VIEW
    public abstract void signInBtnFunctions();
    public abstract void loginBtnFunctions();
}