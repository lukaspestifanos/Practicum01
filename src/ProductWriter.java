import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class ProductWriter
{
    public static void main(String[] args)
    {
        ArrayList<String> productRecords = new ArrayList<>();

        System.out.println("====================================");
        System.out.println("           Product Writer            ");
        System.out.println("====================================");
        System.out.println("Record format:");
        System.out.println("ID, Name, Description, Cost");
        System.out.println("Example: 000001, Pipeweed, Long Bottom Leaf, 600.0");
        System.out.println();

        boolean addMore = true;
        while (addMore)
        {
            String id = SafeInput.getNonZeroLenString("Enter ID (example: 000001)").trim();
            String name = SafeInput.getNonZeroLenString("Enter Product Name").trim();
            String desc = SafeInput.getNonZeroLenString("Enter Description (short sentence)").trim();

            double cost = getRangedDouble("Enter Cost", 0.0, 1000000.0);

            // IMPORTANT: comma + space formatting
            String record = id + ", " + name + ", " + desc + ", " + cost;
            productRecords.add(record);

            System.out.println("\nRecord added:");
            System.out.println(record);
            System.out.println();

            addMore = SafeInput.getYNConfirm("Add another product");
            System.out.println();
        }

        boolean saved = false;
        while (!saved)
        {
            String fileName = SafeInput.getNonZeroLenString("Enter output file name (use ProductTestData.txt)").trim();
            if (!fileName.contains("."))
            {
                fileName += ".txt";
            }

            Path outPath = Paths.get(fileName);

            try (BufferedWriter writer = Files.newBufferedWriter(outPath))
            {
                for (String rec : productRecords)
                {
                    writer.write(rec);
                    writer.newLine();
                }

                System.out.println("Successfully saved " + productRecords.size() + " record(s) to:");
                System.out.println(outPath.toAbsolutePath());
                saved = true;
            }
            catch (IOException e)
            {
                System.out.println("ERROR: Could not write file. Try again (different name/location).");
            }
        }
    }

    // Course-safe double input: loops until valid, no termination
    private static double getRangedDouble(String prompt, double low, double high)
    {
        double value = 0.0;
        boolean valid = false;

        do
        {
            String input = SafeInput.getNonZeroLenString(prompt + " [" + low + " - " + high + "]");

            try
            {
                value = Double.parseDouble(input);
                if (value < low || value > high)
                {
                    System.out.println("Error: value must be between " + low + " and " + high + ".");
                }
                else
                {
                    valid = true;
                }
            }
            catch (NumberFormatException e)
            {
                System.out.println("Error: enter a valid number (example: 125.0).");
            }

        } while (!valid);

        return value;
    }
}
