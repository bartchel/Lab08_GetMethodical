import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);


        int year = 0;
        int month = 0;
        int day = 0;
        int hour = 0;
        int minute = 0;
        int daysInMonth = 0;


        year = SafeInput.getRangedInt(in, "Enter your birth year", 1950, 2015);
        month = SafeInput.getRangedInt(in, "Enter your birth month", 1, 12);


        if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } else if (month == 2) {
            daysInMonth = 29;
        } else {
            daysInMonth = 31;
        }


        day = SafeInput.getRangedInt(in, "Enter your birth day", 1, daysInMonth);
        hour = SafeInput.getRangedInt(in, "Enter your birth hour", 1, 24);
        minute = SafeInput.getRangedInt(in, "Enter your birth minute", 1, 59);


        System.out.println("\nYou were born on " + month + "/" + day + "/" + year +
                " at " + hour + ":" + minute);
    }
}
