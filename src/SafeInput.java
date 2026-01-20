import java.util.Scanner;

public class SafeInput
{
    private static final Scanner pipe = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt)
    {
        String input;
        do
        {
            System.out.print(prompt + ": ");
            input = pipe.nextLine().trim();
            if (input.length() == 0)
            {
                System.out.println("Error: input cannot be empty. Try again.");
            }
        } while (input.length() == 0);

        return input;
    }

    public static int getInt(String prompt)
    {
        int value = 0;
        boolean valid = false;

        do
        {
            System.out.print(prompt + ": ");
            String input = pipe.nextLine().trim();

            try
            {
                value = Integer.parseInt(input);
                valid = true;
            }
            catch (NumberFormatException e)
            {
                System.out.println("Error: enter a valid integer.");
            }
        } while (!valid);

        return value;
    }

    public static int getRangedInt(String prompt, int low, int high)
    {
        int value;
        do
        {
            value = getInt(prompt + " [" + low + " - " + high + "]");
            if (value < low || value > high)
            {
                System.out.println("Error: value must be between " + low + " and " + high + ".");
            }
        } while (value < low || value > high);

        return value;
    }

    public static boolean getYNConfirm(String prompt)
    {
        String response;
        do
        {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().trim();

            if (response.equalsIgnoreCase("Y")) return true;
            if (response.equalsIgnoreCase("N")) return false;

            System.out.println("Error: please enter Y or N.");
        } while (true);
    }
}
