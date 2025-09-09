import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.io.*;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductGenerator {
    public static void main(String[] args) {

        String ID = "";
        String name = "";
        String description = "";
        double cost = 0.0;
        String CSVProductRec = "";

        Scanner in = new Scanner(System.in);
        ArrayList<String> csvProducts = new ArrayList<>();

        boolean done = false;

        do {
            ID = SafeInput.getNonZeroLenString(in, "Enter product ID");
            name = SafeInput.getNonZeroLenString(in, "Enter product name");
            description = SafeInput.getNonZeroLenString(in, "Enter product description");
            cost = SafeInput.getDouble(in, "Enter product cost");


            CSVProductRec = ID + "," + name + "," + description + "," + cost;

            csvProducts.add(CSVProductRec);

            done = SafeInput.getYNConfirm(in, "Are you done?");
        } while (!done);

        for (String p : csvProducts) {
            System.out.println(p);
        }

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\Product.Test.Data.txt");

        try {
            OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));

            for (String rec : csvProducts) {
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }
            writer.close();
            System.out.println("Data file written!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}