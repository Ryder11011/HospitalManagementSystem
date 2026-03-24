package MainPage;
import txtFileEditor.UserTxt;
import javax.swing.*;
import java.util.Objects;

public class ProfilePage extends ProfilePageGUI{

    public ProfilePage(String Username) {
        email = Username;
        UserTxt user = new UserTxt(email);
        name = user.getName();
        phoneNumber = user.getPhoneNumber();
    }

    @Override
    public void confirmBtn() {
        String finish = "";

        if (!Objects.equals(nameTxt.getText(), "")) {
            UserTxt txt = new UserTxt(email_lbl.getText(), "name", nameTxt.getText());
            finish = txt.editName();
        }

        if (!Objects.equals(phoneNumberTxt.getText(), "")) {
            UserTxt txt2 = new UserTxt(email_lbl.getText(), "phoneNumber", phoneNumberTxt.getText());
            finish = txt2.editPhoneNumber();
        }

        if (Objects.equals(finish, "done")) {
            JOptionPane.showMessageDialog(null, "Edited Successfully",
                    "Error", JOptionPane.INFORMATION_MESSAGE);
        }
        nameTxt.setText("");
        phoneNumberTxt.setText("");
        removeUI();
        refresh();
        editEmail.setVisible(true);
        editName.setVisible(true);
        editPhoneNumber.setVisible(true);

    }
}
