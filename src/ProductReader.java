import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ProductReader
{
    public static void main(String[] args)
    {
        System.out.println("====================================");
        System.out.println("           Product Reader            ");
        System.out.println("====================================");
        System.out.println();

        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new java.io.File(".")); // start in project folder

        int result = chooser.showOpenDialog(null);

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

        // Header
        System.out.println(String.format("%-10s %-15s %-30s %-10s",
                "ID#", "Name", "Description", "Cost"));
        System.out.println("======================================================================");

        int lineNum = 0;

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

                // Expected: ID, Name, Description, Cost
                String[] parts = line.split(",", -1);
                if (parts.length != 4)
                {
                    System.out.println("Skipping malformed line " + lineNum + ": " + line);
                    continue;
                }

                String id = parts[0].trim();
                String name = parts[1].trim();
                String desc = parts[2].trim();
                String costStr = parts[3].trim();

                double cost;
                try
                {
                    cost = Double.parseDouble(costStr);
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Skipping line " + lineNum + " (bad cost): " + line);
                    continue;
                }

                System.out.println(String.format("%-10s %-15s %-30s %-10.2f",
                        id, name, desc, cost));
            }
        }
        catch (IOException e)
        {
            System.out.println("ERROR reading file: " + e.getMessage());
            return;
        }

        System.out.println("======================================================================");
        System.out.println("Lines read: " + lineNum);
    }
}
