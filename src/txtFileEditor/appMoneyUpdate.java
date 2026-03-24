package txtFileEditor;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;

public interface appMoneyUpdate extends tempEditor {

    default void addMoney(String amount, String id) {
        try(FileWriter writeFile = new FileWriter("AppMoney.txt", true)) {
            //TO MAKE THE TXT FILE IF IT DOES NOT EXIST;
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }
        try {
            int amount2 = Integer.parseInt(amount);
            try (BufferedReader readDetails = new BufferedReader(new FileReader("AppMoney.txt"))) {
                int count = 0;
                while (true) {
                    String details = readDetails.readLine();
                    if (details == null) {
                        try(FileWriter writeFile = new FileWriter("AppMoney.txt", true)) {
                            writeFile.write(id + "," + amount);
                        }
                        catch (IOException e) {
                            System.out.println("Ouch");
                        }
                        break;
                    }
                    else {
                        String[] eachDetails = details.split(",");
                        if (Objects.equals(eachDetails[0], id)) {
                            int totalAmount = Integer.parseInt(eachDetails[1]) + amount2;
                            String updateString = id + "," + totalAmount + "\n";
                            loadingTemp(count, updateString, "AppMoney.txt");
                            JOptionPane.showMessageDialog(null, "You have successfully entered " + amount + "RM",
                                    "Success", JOptionPane.PLAIN_MESSAGE);
                            break;
                        }
                        count++;
                    }
                }
            }
            catch (IOException e) {
                System.out.println("Ouch");
            }
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Enter a valid amount",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    default String getAmount(String id) {
        String amount = "0";
        try(FileWriter writeFile = new FileWriter("AppMoney.txt", true)) {
            //TO MAKE THE TXT FILE IF IT DOES NOT EXIST;
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("AppMoney.txt"))) {
            while (true) {
                String details = reader.readLine();
                if (details == null) {
                    break;
                }
                else {
                    String[] eachDetails = details.split(",");
                    if (Objects.equals(eachDetails[0], id)) {
                        amount = eachDetails[1];
                    }
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }

        return amount;
    }


}
