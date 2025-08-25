import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductWriter {
    public static void main(String[] args) {

//        a.	ID (a String as before in Person)
//        b.	Name (a String)
//        c.	Description (a String a short sentence)
//        d.	Cost (This is currency so it will be a Java double)

        ArrayList<String> products = new ArrayList<>();

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\ProductTestData.txt");

        Scanner in = new Scanner(System.in);

        boolean done = false;

        String productRec = "";
        String ID = "";
        String Name = "";
        String Description = "";
        Double Cost = 0.0;

        do {

            ID = SafeInput.getNonZeroLenString(in,"enter the ID [6 digits]: ");
            Name = SafeInput.getNonZeroLenString(in,"enter the product name: ");
            Description = SafeInput.getNonZeroLenString(in,"enter the description: ");

            Cost = SafeInput.getDouble(in, "enter the cost: ");

            productRec = ID + ", " + Name + ", "+ Description + ", "+Cost  ;

            products.add(productRec);


            done = SafeInput.getYNConfirm(in, "are you done? [Y/N]: ");




        }while(!done);
        for( String p: products)
            System.out.println(p);

        try
        {
            // Typical java pattern of inherited classes
            // we wrap a BufferedWriter around a lower level BufferedOutputStream
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            // Finally can write the file LOL!

            for(String rec : products)
            {
                writer.write(rec, 0, rec.length());  // stupid syntax for write rec
                // 0 is where to start (1st char) the write
                // rec. length() is how many chars to write (all)
                writer.newLine();  // adds the new line

            }
            writer.close(); // must close the file to seal it and flush buffer
            System.out.println("Data file written!");
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }







    }
}
