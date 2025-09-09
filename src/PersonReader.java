import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.*;

public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;

        try {
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                BufferedReader reader = new BufferedReader(new InputStreamReader(
                        new BufferedInputStream(Files.newInputStream(file, StandardOpenOption.READ))));

                // Print header
                System.out.printf("%-8s %-12s %-12s %-8s %-6s\n", "ID#", "Firstname", "Lastname", "Title", "YOB");
                System.out.println("==============================================================");

                String line;
                while ((line = reader.readLine()) != null) {
                    String[] fields = line.split(",");
                    if (fields.length >= 5) {
                        String id = fields[0];
                        String firstName = fields[1];
                        String lastName = fields[2];
                        String title = fields[3];
                        String yob = fields[4];

                        System.out.printf("%-8s %-12s %-12s %-8s %-6s\n",
                                id, firstName, lastName, title, yob);
                    }
                }
                reader.close();
                System.out.println("\nData file read!");
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!!!");
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}