package txtFileEditor;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public interface FeedbackTxt {

    default void addFeedback(String txt) {
        String txtFile = "feedback.txt";
        String finalDetails = "";

        try (BufferedReader reader = new BufferedReader(new FileReader(txtFile))) {
            while (true) {
                String details = reader.readLine();
                if (details == null) {
                    break;
                }
                else {
                    finalDetails = details;
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }

        int newID = 1;
        if (!finalDetails.equals("")) {
            String[] currentIDDetails = finalDetails.split(",");
            int currentID = Integer.parseInt(currentIDDetails[0]);
            newID += currentID;
        }

        try(FileWriter writeFile = new FileWriter(txtFile, true)) {
            String addTxt = newID + "," + txt + "\n";
            writeFile.write(addTxt);
            JOptionPane.showMessageDialog(null, "Thank you for your feedback",
                    "Success", JOptionPane.PLAIN_MESSAGE);
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }
    }

}
