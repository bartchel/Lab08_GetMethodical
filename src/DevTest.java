import java.util.Scanner;

public class DevTest {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        // Get Name
        String name = SafeInput.getNonZeroLenString(in, "Enter your name");
        System.out.println("Hello " + name);

        // Get Age
        int age = SafeInput.getInt(in, "Enter your age");
        System.out.println("You are " + age + " years old");

        // Get Weight
        double weight = SafeInput.getDouble(in,"Enter your weight");
        System.out.println("You weigh " + weight + " pounds");

        // Get Grade
        int grade = SafeInput.getRangedInt(in, "Enter your grade", 0, 100);
        System.out.println("You have a grade of " + grade);

        // Get Temperature
        double temperature = SafeInput.getRangedDouble(in, "Enter a temperature in Celsius", -50.0, 50.0);
        System.out.println("You entered " + temperature + "°C");

        // Y / N
        boolean confirm = SafeInput.getYNConfirm(in, "Do you want to continue");
        System.out.println("You selected: " + (confirm ? "Yes" : "No"));

        // Get SSN
        String ssn = SafeInput.getRegExString(in, "Enter your SSN (###-##-####)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN accepted: " + ssn);

        in.close();
    }
}
