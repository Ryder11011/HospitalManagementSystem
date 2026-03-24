package Login;
import Customer.MainCustomerForm;
import Manager.MainManagerGUI;
import Staff.StaffMainGUI;
import txtFileEditor.*;
import Doctor.*;

import java.util.Objects;

//THIS CLASS CONTAINS ALL THE BACK END CODE FOR THE LOGIN FORM
public class LoginForm extends Login_gui{
    String ID;
    String password;

    //LOGS THE USER IN
    public void login() {
        ID = email_txt.getText();
        password = password_txt.getText();
        UserTxt user = new UserTxt(ID, password);
        String role = user.userAuthentication();
        if (Objects.equals(role, "customer")) {
            MainCustomerForm form = new MainCustomerForm(ID);
            login_frame.setVisible(false);
        }
        else if (Objects.equals(role, "manager")) {
            MainManagerGUI form = new MainManagerGUI(ID);
            login_frame.setVisible(false);
        }
        else if (Objects.equals(role, "staff")) {
            StaffMainGUI form = new StaffMainGUI(ID);
            login_frame.setVisible(false);
        }
        else if (Objects.equals(role, "doctor")) {
            DocForm form = new DocForm(ID);
            login_frame.setVisible(false);
        }
    }

    //ADDS AN EVENT TO THE signIn_btn BUTTON
    public void signInBtnFunctions() {
        signin_btn.addActionListener(button_click -> {
            SignInForm GUI = new SignInForm();
            GUI.getSignIn();
            login_frame.setVisible(false);
        });
    }

    //ADDS AN EVENT TO THE login_btn BUTTON
    public void loginBtnFunctions() {
        login_btn.addActionListener(button_click -> {
            login();
        });
    }
}
