package txtFileEditor;
import java.io.*;
import java.util.ArrayList;
import java.util.Objects;

public interface AppointmentEditor extends tempEditor {

    default void createAppointment(String patientID, String date, String time, String dateWhenBooked) {
        int latestID = 0;
        int appointmentNumber;
        String doctorID = "NULL";
        String txtFile = "Appointment.txt";
        try (BufferedReader readDetails = new BufferedReader(new FileReader(txtFile))) {
            while (true) {
                String details = readDetails.readLine();
                String[] detailsArray;
                if (details == null) {
                    break;
                }
                else {
                    detailsArray = details.split(",");
                    latestID = Integer.parseInt(detailsArray[0]);
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch1");
        }

        appointmentNumber = latestID + 1;

        String appointmentDetails = String.valueOf(appointmentNumber) + "," + patientID + "," + date + "," + time + "," + dateWhenBooked
                + "," + doctorID + "," + "null" + "," + "null" + "\n";
        try (FileWriter writeFile = new FileWriter(txtFile, true)) {
            writeFile.write(appointmentDetails);
        } catch (IOException e) {
            System.out.println("Ouch");
        }
    }


    default ArrayList<String> getCustomerInfo(String ID) {
        String txtFile = "Appointment.txt";
        ArrayList<String> customerAppointment = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(txtFile))) {
            while (true) {
                String details = reader.readLine();
                if (details == null) {
                    break;
                }
                else {
                    String[] detailsArray = details.split(",");
                    if (Objects.equals(detailsArray[1], ID)) {
                        customerAppointment.add(details);
                    }
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }

        return customerAppointment;
    }

    default void updateAppointment(String feedback, String charges, String appointmentID) {
        String txtFile = "Appointment.txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(txtFile))) {
            int count = 0;
            while (true) {
                String details = reader.readLine();
                if (details == null) {
                    break;
                }
                else {
                    String[] eachDetail = details.split(",");
                    if (Objects.equals(eachDetail[0], appointmentID)) {
                        String txtAppend = eachDetail[0] + "," + eachDetail[1] + "," + eachDetail[2] + "," +
                                eachDetail[3] + "," + eachDetail[4] + "," + eachDetail[5] + ","
                                + feedback + "," + charges;
                        loadingTemp(Integer.parseInt(eachDetail[0]) - 1, txtAppend, txtFile);
                    }
                }
            }
        }
        catch (IOException e) {
            System.out.println("Ouch");
        }
    }

}
