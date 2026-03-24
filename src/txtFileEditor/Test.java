package txtFileEditor;

public class Test implements AppointmentEditor {

    public void stuff() {
        updateAppointment("Nice", "56", "1");
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.stuff();
    }

}
