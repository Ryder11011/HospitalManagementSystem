package txtFileEditor;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;

public class ReceiptTxt {

    String fileName = "Receipt.txt";

    int receiptID;
    String customerID;
    String doctorID;
    String amount;
    String date;

    // Constructor
    public ReceiptTxt(String customerID, String doctorID, String amount) {
        this.customerID = customerID;
        this.doctorID = doctorID;
        this.amount = amount;
        this.date = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());
    }
    public ReceiptTxt(String customerID) {
        this.customerID = customerID;
    }

    // Create a new receipt record
    public void createReceipt() {
        int latestID = 0;

        // Read last ID (increment auto)
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                latestID = Integer.parseInt(parts[0]); // get last receipt ID
            }
        } catch (IOException e) {
            // file may not exist yet, ignore
        }

        receiptID = latestID + 1;

        String record = receiptID + "," + customerID + "," + doctorID + "," + amount + "," + date + "\n";

        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(record);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<String> getIndividualDetails() {
        ArrayList<String> allPayments = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            while (true) {
                String details = reader.readLine();
                if (details == null) {
                    break;
                }
                else {
                    String[] detailsArray = details.split(",");
                    if (Objects.equals(detailsArray[1], customerID)) {
                        allPayments.add(details);
                    }
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }

        return allPayments;
    }
}
