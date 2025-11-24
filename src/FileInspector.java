import javax.swing.JFileChooser;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/**
 * Reads a user-specified text file and prints a summary report.
 */
public class FileInspector {

    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String line;

        // Counters for the summary report
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        // Set the JFileChooser to open in the src directory
        // The default current working directory for an IntelliJ Java project is usually the project root.
        // We set the current directory to "./src/" to meet the requirement.
        chooser.setCurrentDirectory(new File("./src/"));

        try {
            // Display the file chooser dialog
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                // Open the file using the NIO package
                Scanner in = new Scanner(file);

                System.out.println("Processing File: " + selectedFile.getName());
                System.out.println("==========================================");

                // Read the file line by line
                while (in.hasNextLine()) {
                    line = in.nextLine();

                    // Echo the line to the screen
                    System.out.println(line);

                    // Increment line count
                    lineCount++;

                    // Count characters using the String length property
                    charCount += line.length(); // Count characters in the line itself

                    // Count words: Use split to return an array of words
                    // \\s+ matches one or more whitespace characters
                    String[] words = line.split("\\s+");

                    // Check if the line was not just empty or whitespace
                    if (!(line.trim().isEmpty())) {
                        wordCount += words.length;
                    }
                }
                in.close(); // Close the Scanner after reading the file

                System.out.println("==========================================");
                // Print the summary report
                printSummaryReport(selectedFile.getName(), lineCount, wordCount, charCount);

            } else {
                System.out.println("No file selected. Program terminated.");
            }
        } catch (IOException e) {
            // Use try-catch for file exceptions as required
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }

    /**
     * Prints the required summary report of the processed file.
     */
    private static void printSummaryReport(String fileName, int lines, int words, int chars) {
        System.out.println("\n*** File Summary Report ***");
        System.out.println("File Name: " + fileName); // Name of the file the user chose to process
        System.out.println("Number of Lines: " + lines); // Number of lines in the file
        System.out.println("Number of Words: " + words); // Number of words in the file
        System.out.println("Number of Characters: " + chars); // Number of characters in the file
        System.out.println("***************************");
    }
}