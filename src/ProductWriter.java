import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductWriter {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        // Ask user what format to save in
        String typeChoice = SafeInput.getChoice(in,
                "Choose file type to save (CSV/JSON/XML): ",
                new String[]{"CSV", "JSON", "XML"});

        // Pick correct extension
        String extension = switch (typeChoice.toUpperCase()) {
            case "CSV" -> ".csv";
            case "JSON" -> ".json";
            case "XML" -> ".xml";
            default -> ".txt";
        };

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\ProductData" + extension);

        boolean done = false;

        do {
            String ID = SafeInput.getNonZeroLenString(in,"Enter the ID [6 digits]: ");
            String name = SafeInput.getNonZeroLenString(in,"Enter the product name: ");
            String description = SafeInput.getNonZeroLenString(in,"Enter the description: ");
            double cost = SafeInput.getDouble(in,"Enter the cost: ");

            // Create Product object and add to ArrayList
            products.add(new Product(name, description, ID, cost));

            done = SafeInput.getYNConfirm(in, "Are you done? [Y/N]: ");
        } while(!done);

        // Print all objects in console (just to verify)
        for (Product p : products) {
            System.out.println(p.toCSV());
        }

        // Write to chosen file type
        try (BufferedWriter writer = Files.newBufferedWriter(file, CREATE)) {
            for (Product p : products) {
                switch (typeChoice.toUpperCase()) {
                    case "CSV" -> writer.write(p.toCSV());
                    case "JSON" -> writer.write(p.toJSON());
                    case "XML" -> writer.write(p.toXML());
                }
                writer.newLine();
            }
            System.out.println("Data file written to: " + file.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
