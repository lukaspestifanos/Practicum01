import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class PersonGenerator
{
    public static void main(String[] args)
    {
        ArrayList<String> personRecords = new ArrayList<>();

        System.out.println("====================================");
        System.out.println("           Person Generator          ");
        System.out.println("====================================");
        System.out.println("Enter person records in this format:");
        System.out.println("ID, FirstName, LastName, Title, YearOfBirth");
        System.out.println("Example: 000001, Bilbo, Baggins, Esq., 1060");
        System.out.println();

        boolean addMore = true;
        while (addMore)
        {
            String id = SafeInput.getNonZeroLenString("Enter ID (example: 000001)").trim();
            String firstName = SafeInput.getNonZeroLenString("Enter First Name").trim();
            String lastName = SafeInput.getNonZeroLenString("Enter Last Name").trim();
            String title = SafeInput.getNonZeroLenString("Enter Title (Mr., Mrs., Ms., Dr., Esq.)").trim();
            int yob = SafeInput.getRangedInt("Enter Year Of Birth", 0, 3000);

            // IMPORTANT: match sample formatting: comma + space
            String record = id + ", " + firstName + ", " + lastName + ", " + title + ", " + yob;

            // Only add complete records (we only get here after all 5 values are valid)
            personRecords.add(record);

            System.out.println("\nRecord added:");
            System.out.println(record);
            System.out.println();

            addMore = SafeInput.getYNConfirm("Add another person");
            System.out.println();
        }

        // Write to user provided file name (loop until success)
        boolean saved = false;
        while (!saved)
        {
            String fileName = SafeInput.getNonZeroLenString("Enter output file name (use PersonTestData.txt)").trim();
            if (!fileName.contains("."))
            {
                fileName += ".txt";
            }

            Path outPath = Paths.get(fileName);

            try (BufferedWriter writer = Files.newBufferedWriter(outPath))
            {
                for (String rec : personRecords)
                {
                    writer.write(rec);
                    writer.newLine();
                }

                System.out.println("Successfully saved " + personRecords.size() + " record(s) to:");
                System.out.println(outPath.toAbsolutePath());
                saved = true;
            }
            catch (IOException e)
            {
                System.out.println("ERROR: Could not write file. Try again (different name/location).");
            }
        }
    }
}
