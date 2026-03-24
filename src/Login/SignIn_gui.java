package Login;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

//THIS CLASS IS FOR THE FRONTEND FOR THE GUI OF THE REGISTRATION PAGE
public abstract class SignIn_gui extends Login_gui {            //USES THE SAME ELEMENTS FROM THE LOGIN PAGE HENCE THE EXTENDS

    //ADDITIONAL DECLARATIONS FOR THE SIGN-IN PAGE
    JTextField firstname_txt = new JTextField();
    JTextField lastname_txt = new JTextField();
    JTextField number_txt = new JTextField();
    JButton return_btn = new JButton();

    //METHOD THAT GIVES THE SIGN-IN FORM TO THE USER
    public void getSignIn() {
        panelHeight = 600;
        panelWidth = 800;
        basic_gui();
        title(350, 70, "SIGN IN");
        adding_UI();

        //MAXIMIZE THE FORM TO AVOID ANY BOOT UP GLITCHES
        login_frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    //ADDS THE UI FOR THE SIGNUP FORM
    @Override
    public void adding_UI() {
        //FIRST NAME SECTION
        JLabel firstname_lbl = new JLabel();
        firstname_lbl.setOpaque(false);
        firstname_lbl.setText("Enter First Name: ");
        firstname_lbl.setForeground(themeColour);
        firstname_lbl.setFont(new Font("Arial", Font.BOLD, 16));
        firstname_lbl.setBounds(80, 160, 150, 30);
        firstname_txt.setBounds(80, 190, 280, 30);
        firstname_txt.setBorder(null);
        firstname_lbl.setVisible(true);
        firstname_txt.setVisible(true);
        firstname_txt.setBorder(BorderFactory.createCompoundBorder(firstname_txt.getBorder(),
                new EmptyBorder(0, 10, 0, 0)));
        contentPanel.add(firstname_lbl);
        contentPanel.add(firstname_txt);

        //LAST NAME SECTION
        JLabel lastname_lbl = new JLabel();
        lastname_lbl.setOpaque(false);
        lastname_lbl.setText("Enter Last Name: ");
        lastname_lbl.setForeground(themeColour);
        lastname_lbl.setFont(new Font("Arial", Font.BOLD, 16));
        lastname_lbl.setBounds(430, 160, 150, 30);
        lastname_txt.setBounds(430, 190, 290, 30); //290
        lastname_txt.setBorder(null);
        lastname_lbl.setVisible(true);
        lastname_txt.setVisible(true);
        lastname_txt.setBorder(BorderFactory.createCompoundBorder(lastname_txt.getBorder(),
                new EmptyBorder(0, 10, 0, 0)));
        contentPanel.add(lastname_lbl);
        contentPanel.add(lastname_txt);

        //EMAIL ID SECTION
        JLabel email_lbl = new JLabel();
        email_lbl.setOpaque(false);
        email_lbl.setText("Enter Email ID: ");
        email_lbl.setForeground(themeColour);
        email_lbl.setFont(new Font("Arial", Font.BOLD, 16));
        email_lbl.setBounds(80, 240, 150, 30);
        email_txt.setBounds(80, 270, 640, 30); //640
        email_txt.setBorder(null);
        email_lbl.setVisible(true);
        email_txt.setVisible(true);
        email_txt.setBorder(BorderFactory.createCompoundBorder(email_txt.getBorder(),
                new EmptyBorder(0, 10, 0, 0)));
        contentPanel.add(email_lbl);
        contentPanel.add(email_txt);

        //PASSWORD SECTION
        JLabel password_lbl = new JLabel();
        password_lbl.setOpaque(false);
        password_lbl.setText("Enter A Password: ");
        password_lbl.setForeground(themeColour);
        password_lbl.setFont(new Font("Arial", Font.BOLD, 16));
        password_lbl.setBounds(80, 320, 150, 30);
        password_txt.setBounds(80, 350, 640, 30);
        password_txt.setBorder(null);
        password_lbl.setVisible(true);
        password_txt.setVisible(true);
        password_txt.setBorder(BorderFactory.createCompoundBorder(password_txt.getBorder(),
                new EmptyBorder(0, 10, 0, 0)));
        contentPanel.add(password_lbl);
        contentPanel.add(password_txt);

        //PHONE NUMBER SECTION
        JLabel number_lbl = new JLabel();
        number_lbl.setOpaque(false);
        number_lbl.setText("Enter Your Phone Number: ");
        number_lbl.setForeground(themeColour);
        number_lbl.setFont(new Font("Arial", Font.BOLD, 16));
        number_lbl.setBounds(80, 400, 250, 30);
        number_txt.setBounds(80, 430, 640, 30);
        number_txt.setBorder(null);
        number_txt.setBorder(BorderFactory.createCompoundBorder(number_txt.getBorder(),
                new EmptyBorder(0, 10, 0, 0)));
        contentPanel.add(number_lbl);
        contentPanel.add(number_txt);

        //RETURN BUTTON
        return_btn.setBackground(themeColour);
        return_btn.setText("RETURN");
        return_btn.setBounds(280, 500, 120, 40);
        return_btn.setFocusable(false);
        return_btn.setBorder(null);
        contentPanel.add(return_btn);
        returnBtnFunctions();

        //SIGN IN BUTTON
        signin_btn.setBackground(themeColour);
        signin_btn.setText("SIGN UP");
        signin_btn.setBounds(430, 500, 120, 40);
        signin_btn.setFocusable(false);
        signin_btn.setBorder(null);
        contentPanel.add(signin_btn);
        signInBtnFunctions();                                                              //FROM THE LOGIN PAGE
    }

    //FUNCTIONS OF THE BUTTONS
    //THEIR FUNCTIONS CAN BE CALLED LATER
    public abstract void returnBtnFunctions();
}