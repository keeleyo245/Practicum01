import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.*;

public class ProductReader {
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

                System.out.printf("%-8s %-20s %-30s %-10s\n",
                        "ID", "Name", "Description", "Cost");
                System.out.println("==========================================================================");

                String line;
                while ((line = reader.readLine()) != null) {
                    String[] fields = line.split(",");
                    if (fields.length >= 4) {
                        String id = fields[0];
                        String name = fields[1];
                        String description = fields[2];
                        String cost = fields[3];

                        System.out.printf("%-8s %-20s %-30s %-10s\n",
                                id, name, description, cost);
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