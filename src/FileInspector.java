
import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileInspector {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();

        // Open the file chooser in the project's src folder
        chooser.setCurrentDirectory(new File("src"));

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {

            File selectedFile = chooser.getSelectedFile();

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            try (BufferedReader reader = new BufferedReader(new FileReader(selectedFile))) {

                String line;

                System.out.println("\nFile Contents:");
                System.out.println("-------------------------");

                while ((line = reader.readLine()) != null) {

                    System.out.println(line);

                    lineCount++;
                    charCount += line.length();

                    String trimmedLine = line.trim();

                    if (!trimmedLine.isEmpty()) {
                        wordCount += trimmedLine.split("\\s+").length;
                    }
                }

                System.out.println("\nFile Summary Report");
                System.out.println("-------------------------");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);

            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }

        } else {
            System.out.println("No file was selected.");
        }
    }
}
