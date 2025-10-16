import java.util.Scanner;

public class DevTest {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        //test for getNonZeroLengthString
        String name = getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello " + name);

        //2nd test for the SafeInput Library file
        name = getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello " + name);

        //test for get int
        int age = getInt(in, "Enter your age");
        System.out.println("you are " + age + "years old");

        //2nd test for the library file
        age = SafeInput.getInt(in, "Enter your age");
        System.out.println("you are " + age + "years old");

        //Test for get double
        double weight = getDouble(in,"Enter your weight");
        System.out.println("you weigh " + weight + "pounds");

        //Test for getRangedInt
        int grade = gradeRangedInt(in, "Enter your grade (0 - 100)", 0, 100);
        System.out.println("You have a grade of " + grade);

    }
    /**
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";// Set this to zero length. Loop runs until it isn't


        do
        {
            System.out.print("\n" +prompt + ": "); // show prompt add space
            retString = pipe.nextLine();

            if (retString.isEmpty())
            {
                System.out.println("You must enter at least one character");
            }

        }while(retString.isEmpty());

        return retString;

    }
    /**
     *a method that prompts for and returns an interger value
     * @param pipe the scanner to use for input
     * @param prompt the prompt to display to the user to indicate what to input
     * @return any interger value
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        int retInt = 0;
        String trash = "";
        boolean done = false;

        do{
            System.out.println("\n" + prompt + "\n");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                pipe.nextLine();
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("you must enter a valid integer, not: " + trash);
            }
        }while();
    }

    public static double getDouble(Scanner pipe, String prompt)
    /**
     *a method that prompts for and returns an double value
     * @param pipe the scanner to use for input
     * @param prompt the prompt to display to the user to indicate what to input
     * @return any double value
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        double retVal = 0;
        String trash = "";
        boolean done = false;

        do{
            System.out.println("\n" + prompt + "\n");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("you must enter a valid double, not: " + trash);
            }

        }while();
    }
    /**
     *a method that prompts for and returns an integer value within range
     * @param pipe the scanner to use for input
     * @param prompt the prompt to display to the user to indicate what to input
     * @param high highest accepted int, inclusive
     * @param low lowest accepted int, inclusive
     * @return any int value inclusive
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retInt = 0;
        String trash = "";
        boolean done = false;

        do{
            System.out.println("\n" + prompt + " [" + low + " - " + high + "]" + "\n");
            if (pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine();

                if (pipe.hasNextInt())
                {
                    retInt = pipe.nextInt();
                    pipe.nextLine();
                    if (retInt < low || retInt > high)
                    {
                        System.out.println("You must enter a number between: " + low + " - " + high + ", not: " + retInt);
                    }
                    else
                    {
                        done = true;
                    }
                }

                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("you must enter a valid integer, not: " + trash);
            }
        }while();
    }
}
