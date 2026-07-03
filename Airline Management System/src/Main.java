import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Airline airline = new Airline();
        // This creates one Airline object — the one "system" that holds all the flights.

        // Sample flights
        airline.addFlight(new Flight("PK101", "Karachi", "Lahore", 5));
        airline.addFlight(new Flight("PK202", "Lahore", "Islamabad", 0));
        airline.addFlight(new Flight("PK303", "Islamabad", "Karachi", 3));

        // This creates a new flight and immediately adds it to the airline's list.
        // It does this three times to set up some sample data.

        int choice;

        do
        {
            System.out.println("\n--- Airline Management System ---");
            System.out.println("1. List all flights");
            System.out.println("2. Register a customer on a flight");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // clear leftover newline

            switch (choice)
            {
                case 1:
                    airline.listFlights();
                    break;
                case 2:
                    System.out.print("Enter flight number: ");
                    String flightNumber = scanner.nextLine();
                    String result = airline.registerCustomer(flightNumber);
                    System.out.println(result);
                    break;
                case 3:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }

        } while (choice != 3);

        scanner.close();
    }
}