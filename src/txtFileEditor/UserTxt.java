package txtFileEditor;
import javax.swing.*;
import java.io.*;
import java.util.Objects;

//CONTROLS, VIEWS AND EDITS THE USERS TXT FILE
public class UserTxt implements tempEditor {
    String ID;
    public String name;
    private String password;
    public String phoneNumber;
    public String role;

    //CONSTRUCTORS
    //THERE ARE 3 CONSTRUCTORS BECAUSE ONLY 3 POSSIBLE COMBINATIONS OF INPUTS ARE GOING TO BE USED TO ACCESS THE FILE
    public UserTxt(String iD) {
        ID = iD;
    }
    public UserTxt(String iD, String Password) {
        ID = iD;
        password = Password;
    }
    public UserTxt(String iD, String Name, String Password, String PhoneNumber, String Role) {  //UserTxt addusers = new UserTxt(ID, name, password, phonenumber, "customer");
        ID = iD;
        name = Name;
        password = Password;
        phoneNumber = PhoneNumber;
        role = Role;
    }
    public UserTxt(String iD, String variable, String variableName) {
        ID = iD;
        getGeneralDetails();
        if (Objects.equals(variable, "name")) {
            name = variableName;
        }
        else if (Objects.equals(variable, "password")) {
            password = variableName;
        }
        else if (Objects.equals(variable, "phoneNumber")) {
            phoneNumber = variableName;
        }
    }


    //JUST TO MAKE SURE NO COMMAS EXIT
    public boolean commaExist(String attribute) {
        boolean NoComa = false;
        for (int i = 0; i < attribute.length(); i++) {
            char character = attribute.charAt(i);
            if (character == ',') {
                NoComa = true;
            }
        }
        return NoComa;
    }

    //JUST TO CHECK IF AN EMAIL ID EXISTS
    public boolean emailExist(String emailID) {
        try (BufferedReader readDetails = new BufferedReader(new FileReader("Users.txt"))) {
            while (true) {
                String details = readDetails.readLine();
                String[] detailsArray;
                if (details == null) {
                    break;
                }
                else {
                    detailsArray = details.split(",");
                }
                if (Objects.equals(detailsArray[0], emailID)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("ouch");
        }
        return false;
    }

    //THE FOLLOWING LINES OF CODE CHECKS IF THE PASSWORD MATCHES THE GIVEN USERNAME
    public String userAuthentication() {
        if (Objects.equals(ID, "")) {
            JOptionPane.showMessageDialog(null, "Email ID field is empty",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return "failed";
        }
        else if (!emailExist(ID)) {
            JOptionPane.showMessageDialog(null, "Email ID Does Not Exist",
                    "Invalid Email", JOptionPane.ERROR_MESSAGE);
            return "failed";
        }
        try (BufferedReader readDetails = new BufferedReader(new FileReader("Users.txt"))) {
            while (true) {
                String details = readDetails.readLine();
                String[] detailsArray;
                if (details == null) {
                    break;
                }
                else {
                    detailsArray = details.split(",");
                }
                if (Objects.equals(detailsArray[0], ID) && Objects.equals(detailsArray[2], password)) {
                    return detailsArray[4];
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }
        JOptionPane.showMessageDialog(null, "The Login Details Entered are Invalid,\n" +
                        "If you do not have an account then you can register",
                "Invalid Details", JOptionPane.ERROR_MESSAGE);
        return "failed";
    }



    //CHECK IF THE ATTRIBUTES ARE IN THE CORRECT FORMAT
    //ID/EMAIL MUST HAVE @mail.apu.edu.my
    //NAME MUST NOT HAVE COMMAS OR JUST BE BLANK
    //PASSWORD MUST BE MORE THAN 4 CHARACTERS LONG AND MUST HAVE A NUMBER OR A SYMBOL
    //PHONE NUMBER MUST BE A 10-DIGIT NUMBER
    public String checkID() {                                    //CHECKS IF THE EMAIL IS IN THE CORRECT FORMAT
        String[] IDnDomain;
        if (Objects.equals(ID, "")) {
            JOptionPane.showMessageDialog(null, "Email ID cannot be Empty",
                    "No Email Given", JOptionPane.INFORMATION_MESSAGE);
            return "ID blank";
        }
        else if (commaExist(ID)) {
            JOptionPane.showMessageDialog(null, "Email ID cannot have commas",
                    "Comma In Email", JOptionPane.INFORMATION_MESSAGE);
            return "comma exists";
        }
        else if (emailExist(ID)) {
            JOptionPane.showMessageDialog(null, "Email ID already exists",
                    "Email Exists", JOptionPane.INFORMATION_MESSAGE);
            return "email exists";
        }
        IDnDomain = ID.split("@");
        if (IDnDomain.length == 2) {
            String end = IDnDomain[1];
            if (Objects.equals(end, "mail.apu.edu.my")) {
                return "correct";
            }
        }
        JOptionPane.showMessageDialog(null, "An error occured with your email",
                "Error", JOptionPane.INFORMATION_MESSAGE);
        return "invalid format";
    }

    public String checkName() {                                  //CHECKS IF NAME IS IN THE CORRECT FORMAT
        if (Objects.equals(name, " ")) {
            JOptionPane.showMessageDialog(null, "Name field cannot be blank",
                    "Error", JOptionPane.INFORMATION_MESSAGE);
            return "name blank";
        }
        else if (commaExist(name)) {
            JOptionPane.showMessageDialog(null, "Name cannot have commas",
                    "Comma In Name", JOptionPane.INFORMATION_MESSAGE);
            return "comma exists";
        }
        return "correct";
    }

    public String checkPassword() {                               //CHECKS IF THE PASSWORD IS IN THE CORRECT FORMAT
        int securityLevel = 0;
        int characterCount = 0;
        char[] symbols = {'@', '#', '$', '%', '&', '*', '?'};
        if (commaExist(password)) {
            return "comma exists";
        }
        for (int i = 0; i < password.length(); i++) {
            int character = password.charAt(i);
            if (character >= '0' && character <= '9') {
                securityLevel++;
            }
            for (char symbol : symbols) {
                if (character == symbol) {
                    securityLevel++;
                }
            }
            if ((character > 'a' && character < 'z') || (character > 'A' && character < 'Z')) {
                characterCount++;
            }
        }
        if (securityLevel > 0 && characterCount >= 4) {
            return "correct";
        }
        else {
            JOptionPane.showMessageDialog(null,
                    "Password is not secure, Use atleast 4 letters and symbols or numbers to make it secure",
                    "Comma In Email", JOptionPane.WARNING_MESSAGE);
            return "insecure password";
        }
    }

    public String checkNumber() {
        int numberCount = 0;
        if (Objects.equals(phoneNumber, "")) {
            return "blank";
        }
        for (int i = 0; i < phoneNumber.length(); i++) {
            int character = phoneNumber.charAt(i);
            if (character < '0' || character > '9') {
                JOptionPane.showMessageDialog(null, "The Number you have Provided May not exist",
                        "Error", JOptionPane.INFORMATION_MESSAGE);
                return "invalid number";
            }
            else {
                numberCount++;
            }
        }
        if (numberCount == 10) {
            return "correct";
        }
        else {
            JOptionPane.showMessageDialog(null, "The Number you have Provided May not exist",
                    "Error", JOptionPane.INFORMATION_MESSAGE);
            return "invalid number";
        }
    }


    //THE FOLLOWING LINES OF CODES ADD A USER AND THEIR DETAILS TO THE TXT FILE
    //THEY ARE ADDED IN THE FORMAT "ID","name","password","phone number", "role"
    //THE ROLE SHOWS WHAT PAGE THEY ARE TO BE TAKEN TO WHEN THEY ARE ADDED
    //HOWEVER, ONLY ADDS WHEN ALL THE DETAILS ARE IN THE CORRECT FORMAT
    public String addUser() {
        String[] formattedDetails = {checkID(), checkName(), checkPassword(), checkNumber()};
        for (String format : formattedDetails) {
            if (!Objects.equals(format, "correct")) {
                return "ouch";
            }
        }
        String userDetails = ID + "," + name + "," + password + "," + phoneNumber + "," + role + "\n";
        try(FileWriter writeFile = new FileWriter("Users.txt", true)) {
            writeFile.write(userDetails);
            return "done";
        }
        catch (IOException e) {
            return "ouch";
        }
    }


    //THE FOLLOWING ARE THE LINES OF CODE THAT HAVE TO DO WITH GETTING SPECIFIC INFO BASED ON THE USERS USERNAME
    //THE FOLLOWING CAN BE RELEASED, THE NAME, THE NUMBER, THE PASSWORD
    public String getName() {
        try (BufferedReader readDetails = new BufferedReader(new FileReader("Users.txt"))) {
            while (true) {
                String details = readDetails.readLine();
                String[] detailsArray;
                if (details == null) {
                    break;
                }
                else {
                    detailsArray = details.split(",");
                }
                if (Objects.equals(detailsArray[0], ID)) {
                    return detailsArray[1];
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }
        return "No Name Found";
    }

    public String getPhoneNumber() {
        try (BufferedReader readDetails = new BufferedReader(new FileReader("Users.txt"))) {
            while (true) {
                String details = readDetails.readLine();
                String[] detailsArray;
                if (details == null) {
                    break;
                }
                else {
                    detailsArray = details.split(",");
                }
                if (Objects.equals(detailsArray[0], ID)) {
                    return detailsArray[3];
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }
        return "No Number Found";
    }
    public String getPassword() {
        try (BufferedReader readDetails = new BufferedReader(new FileReader("Users.txt"))) {
            while (true) {
                String details = readDetails.readLine();
                String[] detailsArray;
                if (details == null) {
                    break;
                }
                else {
                    detailsArray = details.split(",");
                }
                if (Objects.equals(detailsArray[0], ID)) {
                    return detailsArray[2];
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }
        return "No Password Found";
    }
    public String getGeneralDetails() {
        try (BufferedReader readDetails = new BufferedReader(new FileReader("Users.txt"))) {
            while (true) {
                String details = readDetails.readLine();
                String[] detailsArray;
                if (details == null) {
                    break;
                }
                else {
                    detailsArray = details.split(",");
                }
                if (Objects.equals(detailsArray[0], ID)) {
                    name = detailsArray[1];
                    password = detailsArray[2];
                    phoneNumber = detailsArray[3];
                    role = detailsArray[4];
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }
        return "No Details Found";
    }


    //THE FOLLOWING ARE TO UPDATE THE INDIVIDUAL DATA BASED ON THE USERS INPUTS
    //THEY FUNCTIONS TAKE IN THE USERNAME AND THE FIELD THEY WISH TO UPDATE AND THE SYSTEM UPDATES THE FIELD
    //THIS CAN ALLOW THE USERS TO EDIT THEIR INFO AND SO ON
    public String editName() {                                                             //ALLOWS THE USER TO EDIT HIS OR HER NAME
        String nameFormat = checkName();
        if (Objects.equals(nameFormat, "correct")) {
            String newDetails = ID + "," + name + "," + password + "," + phoneNumber + "," + role;
            try (BufferedReader readDetails = new BufferedReader(new FileReader("Users.txt"))) {
                int count = 0;
                while (true) {
                    String details = readDetails.readLine();
                    if (details == null) {
                        break;
                    }
                    else {
                        String[] detailsArray = details.split(",");
                        if (Objects.equals(detailsArray[0], ID)) {
                            loadingTemp(count, newDetails, "Users.txt");
                            return "done";
                        }
                        else {
                            count++;
                        }
                    }
                }
            }
            catch (IOException e) {
                System.out.println("ouch");
            }
        }
        else {
            return "incorrect format";
        }
        return "unable to update";
    }
    public String editPhoneNumber() {                                               //ALLOWS THE USER TO EDIT HIS OR HER OWN PHONE NUMBER
        String numberFormat = checkNumber();
        if (Objects.equals(numberFormat, "correct")) {
            String newDetails = ID + "," + name + "," + password + "," + phoneNumber + "," + role;
            try (BufferedReader readDetails = new BufferedReader(new FileReader("Users.txt"))) {
                int count = 0;
                while (true) {
                    String details = readDetails.readLine();
                    if (details == null) {
                        break;
                    }
                    else {
                        String[] detailsArray = details.split(",");
                        if (Objects.equals(detailsArray[0], ID)) {
                            loadingTemp(count, newDetails, "Users.txt");
                            return "done";
                        }
                        else {
                            count++;
                        }
                    }
                }
            }
            catch (IOException e) {
                System.out.println("ouch");
            }
        }
        else {
            return "incorrect format";
        }
        return "unable to update";
    }

    //TO DELETE A USER FROM THE TXT FILE
    public String deleteUser() {
        try {
            File inputFile = new File("Users.txt");
            File tempFile = new File("Users_temp.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                if (!details[0].equals(ID)) {
                    writer.write(line + System.lineSeparator());
                } else {
                    found = true;
                }
            }

            writer.close();
            reader.close();

            if (!inputFile.delete()) return "failed";
            if (!tempFile.renameTo(inputFile)) return "failed";

            return found ? "done" : "failed";
        } catch (IOException e) {
            e.printStackTrace();
            return "failed";
        }
    }


}