package txtFileEditor;

import java.io.*;
import java.util.*;

public class AppointmentTxt {

    //FILEPATH
    String txtFile = "Appointment.txt";

    //VARIABLES REQUIRED FOR THE APPOINTMENTS
    int appointmentNumber;
    String patientID;
    String date;
    String time;
    String dateWhenBooked;
    String doctorID;

    //CONSTRUCTOR
    public AppointmentTxt(int AppointmentNumber, String PatientID, String Date, String Time, String DateWhenBooked,
                          String DoctorID) {
        appointmentNumber = AppointmentNumber;
        patientID = PatientID;
        date = Date;
        time = Time;
        dateWhenBooked = DateWhenBooked;
        doctorID = DoctorID;
    }
    public AppointmentTxt(String PatientID, String Date, String Time, String DateWhenBooked, String DoctorID) {
        patientID = PatientID;
        date = Date;
        time = Time;
        dateWhenBooked = DateWhenBooked;
        doctorID = DoctorID;
    }

    //METHODS
    //TO CREATE AN APPOINTMENT
    public void createAppointment() {
        int latestID = 0;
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
                + "," + doctorID + "\n";
        try (FileWriter writeFile = new FileWriter(txtFile, true)) {
            writeFile.write(appointmentDetails);
        } catch (IOException e) {
            System.out.println("Ouch");
        }
    }




}