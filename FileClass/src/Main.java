import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        File file = new File("data.txt");// this is a reference path

        // Write data
        //writeData(file, input); // this commented as i want the read function to be executed only

        // Read and display data
        readData(file);

        input.close();
    }

    // WRITE DATA FUNCTION
    public static void writeData(File file, Scanner scanner) throws IOException {
        PrintWriter output = new PrintWriter(new FileWriter(file, true));  // Append mode

        System.out.print("Enter first name: ");
        String firstName = scanner.next();

        System.out.print("Enter last name: ");
        String lastName = scanner.next();

        System.out.print("Enter score: ");
        int score = scanner.nextInt();

        output.println(firstName + " " + lastName + " " + score);
        output.close();

        System.out.println("Data written successfully!");
    }

    // READ DATA FUNCTION
    public static void readData(File file) throws IOException {
        if (!file.exists()) {
            System.out.println("File does not exist.");
            return;
        }

        Scanner scanner = new Scanner(file);

        System.out.println("\n===== STUDENT RECORDS =====");
        while (scanner.hasNext()) {
            String firstName = scanner.next();
            String lastName = scanner.next();
            int score = scanner.nextInt();

            System.out.println("Name: " + firstName + " " + lastName + ", Score: " + score);
        }

        scanner.close();
    }
}