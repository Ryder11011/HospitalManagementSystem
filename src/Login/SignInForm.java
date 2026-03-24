package Login;
import Customer.MainCustomerForm;
import txtFileEditor.*;
import java.util.Objects;

//THIS CLASS CONTAINS ALL THE BACKEND CODE FOR THE SIGN-IN FORM
public class SignInForm extends SignIn_gui {
    String email;
    String name;
    String password;
    String phoneNumber;

    //THIS METHOD HELPS IN THE SIGN-IN PROCESS.
    //IT GETS ALL THE VARIABLES FROM THE USER INPUT (THE TEXTBOXES) AND ASSIGNS THEM TO A VARIABLE
    //THEN THE CLASS IS CALLED THAT APPENDS THE USER DETAILS TO THE TEXT FILES AND THE VARIABLES R INPUT INTO THE CONSTRUCTOR
    public void signIn() {
        name = firstname_txt.getText() + " " + lastname_txt.getText();
        email = email_txt.getText();
        password = password_txt.getText();
        phoneNumber = number_txt.getText();
        UserTxt user = new UserTxt(email, name, password, phoneNumber, "customer");
        String add = user.addUser();
        if (!Objects.equals(add, "ouch")) {
            MainCustomerForm mainForm = new MainCustomerForm(email);
            login_frame.setVisible(false);
        }
    }

    //ADDS AN EVENT TO THE return_btn BUTTON
    @Override
    public void returnBtnFunctions() {
        return_btn.addActionListener(_ -> {
            LoginForm GUI = new LoginForm();
            GUI.getLogin();
            login_frame.setVisible(false);
        });
    }

    //ADDS AN EVENT TO THE signIn BUTTON
    @Override
    public void signInBtnFunctions() {
        signin_btn.addActionListener(_ -> signIn());
    }

    @Override
    public void loginBtnFunctions() {

    }

}