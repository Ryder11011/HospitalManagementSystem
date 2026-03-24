package txtFileEditor;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public interface tempEditor {

    default void loadingTemp(int index, String newDetails, String filePath) {                        //GENERAL FUNCTIONS THAT HELPS WITH EDITING THE DETAILS
        try (BufferedReader readDetails = new BufferedReader(new FileReader(filePath))) {
            int count = 0;
            try (FileWriter fw = new FileWriter("Temp.txt", false)) {
                //To empty the temp file of unnecessary data
                //Also helps makee the temp file if it does not exist
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            while (true) {
                String details = readDetails.readLine();
                if (details == null) {
                    break;
                }
                else if (count == index) {
                    try(FileWriter writeFile = new FileWriter("Temp.txt", true)) {
                        writeFile.write(newDetails + "\n");
                        count++;
                    }
                    catch (IOException e) {
                        System.out.println("ouch");
                    }
                }
                else {
                    try(FileWriter writeFile = new FileWriter("Temp.txt", true)) {
                        writeFile.write(details + "\n");
                        count++;
                    }
                    catch (IOException e) {
                        System.out.println("ouch");
                    }
                }
            }
            try (BufferedReader tempDetails = new BufferedReader(new FileReader("Temp.txt"))) {
                try (FileWriter fw = new FileWriter(filePath, false)) {
                    //To empty the temp file of unnecessary data
                }
                catch (IOException e) {
                    e.printStackTrace();
                }
                while (true) {
                    String details = tempDetails.readLine();
                    if (details == null) {
                        break;
                    }
                    else {
                        try(FileWriter writeFile = new FileWriter(filePath, true)) {
                            writeFile.write(details + "\n");
                            count++;
                        }
                        catch (IOException e) {
                            System.out.println("ouch");
                        }
                    }
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }
    }

}
