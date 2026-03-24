package Customer;
import java.time.LocalDate;
import java.time.DayOfWeek;

public interface DateCodes {


    //RETURNS THE CURRENT DATE
    default String[] todayDate() {
        LocalDate today = LocalDate.now();
        int day = today.getDayOfMonth();
        int month = today.getMonthValue();
        int year = today.getYear();

        String[] date = {String.valueOf(day), String.valueOf(month), String.valueOf(year)};
        return date;
    }

    //SHOWS THE DATES THAT ARE AVAILABLE
    default String[] availableDates() {
        String[] todayDate = todayDate();
        int day = Integer.parseInt(todayDate[0]);
        int month = Integer.parseInt(todayDate[1]);
        int year = Integer.parseInt(todayDate[2]);
        int count = 0;
        while (count < 100) {
            count++;
            if (month == 1 || month == 3 || month == 5 ||
                    month == 7 || month == 8 || month == 10 || month == 12) {
                day++;
                if (day == 31) {
                    month++;
                    day = 0;
                }
            }
            else if (month == 13) {
                year++;
                month = 1;
                day = 1;
            }
            else {
                day++;
                if (day == 30) {
                    month++;
                    day = 0;
                }
            }
        }
        String[] datesAvailable = {String.valueOf(day), String.valueOf(month), String.valueOf(year)};
        return datesAvailable;
    }

}
