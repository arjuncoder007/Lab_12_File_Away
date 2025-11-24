import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Collects data from the user and saves it to a CSV text file.
 * Requires the SafeInput utility class to be present in the project.
 */
public class DataSaver {

    public static void main(String[] args) {
        // Assume SafeInput is available and configured to use System.in
        Scanner console = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();
        boolean done = false;
        String firstName, lastName, idNumber, email;
        int yearOfBirth;
        String CSVRecord;

        System.out.println("--- Data Collection for CSV File ---");

        // Loop the data input routine
        while (!done) {
            // Get data using SafeInput (assumed to be a utility class for validation)
            firstName = SafeInput.getNonZeroLenString(console, "Enter First Name"); // First Name [cite: 37]
            lastName = SafeInput.getNonZeroLenString(console, "Enter Last Name"); // Last Name [cite: 38]
            // ID Number (a zero replaced string of 6 digits, e.g., 000001) [cite: 39]
            idNumber = SafeInput.getRegExString(console, "Enter ID Number (e.g., 000001)", "^\\d{6}$");
            email = SafeInput.getNonZeroLenString(console, "Enter Email"); // Email [cite: 40]
            // Year of Birth (a four digit integer, e.g., 1978) [cite: 41]
            yearOfBirth = SafeInput.getRangedInt(console, "Enter Year of Birth (e.g., 1978)", 1900, 2024);

            // Construct the CSV record: Comma Separated Values
            // Format: Bilbo, Baggins, 000001, BBaggins@shire.net, 1044 [cite: 43]
            CSVRecord = firstName + "," + lastName + "," + idNumber + "," + email + "," + yearOfBirth;

            // Save the CSV record into the ArrayList
            records.add(CSVRecord);
            System.out.println("Record added: " + CSVRecord);

            // Prompt to continue
            done = SafeInput.getYNConfirm(console, "Are you finished entering records?"); // Loop the data input
        }

        System.out.println("\n--- Writing Data to File ---");

        // Once completed, prompt for the file name
        String fileName = SafeInput.getNonZeroLenString(console, "Enter the file name to save (e.g., my_data.csv)");

        // Ensure the filename has the .csv extension
        if (!fileName.toLowerCase().endsWith(".csv")) {
            fileName += ".csv"; // Add the .csv extension [cite: 45]
        }

        // Define the file path in the src directory
        // The file should be in the src directory of the IntelliJ project [cite: 46]
        Path file = Paths.get("src/" + fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            // Write each record from the ArrayList to the file
            for (String rec : records) {
                writer.write(rec, 0, rec.length());
                writer.newLine(); // Add a newline character after each record
            }
            System.out.println("Data successfully written to file: " + file.toAbsolutePath());

        } catch (IOException e) {
            // Use try-catch for file exceptions as required
            System.out.println("An error occurred while writing the file: " + e.getMessage());
        }
    }
}