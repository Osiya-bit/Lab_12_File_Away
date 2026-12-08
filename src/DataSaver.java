
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {

    public static void main(String[] args) {

        Scanner pipe = new Scanner(System.in);

        ArrayList<String> records = new ArrayList<>();

        boolean addAnother = true;
        int idNumber = 1;

        while (addAnother) {

            System.out.println("\nEnter information for the record:");

            String firstName = SafeInput.getNonZeroLenString(pipe, "Enter First Name");
            String lastName = SafeInput.getNonZeroLenString(pipe, "Enter Last Name");
            String email = SafeInput.getNonZeroLenString(pipe, "Enter Email");
            int yearOfBirth = SafeInput.getInt(pipe, "Enter Year of Birth");

            String id = String.format("%06d", idNumber);

            String record = firstName + ", " + lastName + ", " + id
                    + ", " + email + ", " + yearOfBirth;

            records.add(record);

            idNumber++;

            addAnother = SafeInput.getYNConfirm(pipe,
                    "Would you like to enter another record?");
        }

        String fileName = SafeInput.getNonZeroLenString(pipe,
                "Enter a file name (without .csv)");

        if (!fileName.toLowerCase().endsWith(".csv")) {
            fileName += ".csv";
        }

        try (PrintWriter writer = new PrintWriter(
                new FileWriter("src/" + fileName))) {

            for (String record : records) {
                writer.println(record);
            }

            System.out.println("\nYour data was successfully saved to src/" + fileName);

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }

        pipe.close();
    }
}
