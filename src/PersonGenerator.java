import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.io.*;

import static java.nio.file.StandardOpenOption.CREATE;

public class PersonGenerator {
    public static void main(String[] args) {

        /*
        a. ID
        b.)FirstName
        c.)LastName
        d.)Title
        e.)YearOfBirth
         */

        String ID = "";
        String firstname = "";
        String lastname = "";
        String title = "";
        String CSVPersonRec = "";
        int yearOfBirth = 0;

        Scanner in = new Scanner(System.in);
        ArrayList<String> csvPerson = new ArrayList<>();

        boolean done = false;

        do{
            ID = SafeInput.getNonZeroLenString(in, "Enter ID");
            firstname = SafeInput.getNonZeroLenString(in, "Enter firstname");
            lastname = SafeInput.getNonZeroLenString(in, "Enter lastname");
            title = SafeInput.getNonZeroLenString(in, "Enter title");
            yearOfBirth = SafeInput.getRangedInt(in, "Enter your YOB", 1000, 9999);

            CSVPersonRec = ID + "," + firstname + "," + lastname + "," + title + "," + yearOfBirth;

            csvPerson.add(CSVPersonRec);

            done = SafeInput.getYNConfirm(in, "Are you done?");
        }while(!done);

        for(String p:csvPerson)
        {
            System.out.println(p);
        }


        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\Person.Test.Data.txt");

        try {
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            for (String rec : csvPerson) {
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }
            writer.close();
            System.out.println("Data file written!");
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }















    }
}