import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PersonReader
{
    public static void main(String[] args)
    {
        System.out.println("====================================");
        System.out.println("            Person Reader            ");
        System.out.println("====================================");
        System.out.println();

        // JFileChooser to select the file
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new java.io.File(".")); // start in project folder

        int result = chooser.showOpenDialog(null);

        // If user cancels, use SafeInput to ask whether to try again
        while (result != JFileChooser.APPROVE_OPTION)
        {
            boolean tryAgain = SafeInput.getYNConfirm("No file selected. Try again");
            if (!tryAgain)
            {
                System.out.println("No file chosen. Ending program.");
                return;
            }
            result = chooser.showOpenDialog(null);
        }

        Path filePath = chooser.getSelectedFile().toPath();

        System.out.println("Chosen file: " + filePath.toAbsolutePath());
        System.out.println();

        // Column headers using String.format
        System.out.println(String.format("%-10s %-15s %-15s %-10s %-6s",
                "ID#", "Firstname", "Lastname", "Title", "YOB"));
        System.out.println("==========================================================");

        int lineNum = 0;

        // NIO BufferedReader for file input (no Scanner)
        try (BufferedReader reader = Files.newBufferedReader(filePath))
        {
            String line;
            while ((line = reader.readLine()) != null)
            {
                lineNum++;
                line = line.trim();
                if (line.length() == 0)
                {
                    continue;
                }

                // Expect: ID, FirstName, LastName, Title, YearOfBirth
                // Works whether there are spaces after commas or not.
                String[] parts = line.split(",", -1);
                if (parts.length != 5)
                {
                    System.out.println("Skipping malformed line " + lineNum + ": " + line);
                    continue;
                }

                String id = parts[0].trim();
                String first = parts[1].trim();
                String last = parts[2].trim();
                String title = parts[3].trim();
                String yobStr = parts[4].trim();

                int yob;
                try
                {
                    yob = Integer.parseInt(yobStr);
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Skipping line " + lineNum + " (bad YOB): " + line);
                    continue;
                }

                // Print one formatted row
                System.out.println(String.format("%-10s %-15s %-15s %-10s %-6d",
                        id, first, last, title, yob));
            }
        }
        catch (IOException e)
        {
            System.out.println("ERROR reading file: " + e.getMessage());
        }

        System.out.println("==========================================================");
    }
}
