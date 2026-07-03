import java.util.ArrayList;

public class Airline
{
    private ArrayList<Flight> flights; // I'll have a list, and every item inside it will be a Flight object.
    // flights is the name of the ArrayList

    public Airline()
    {
        flights = new ArrayList<Flight>(); // This creates an empty list.
    }

    public void addFlight(Flight flight) // Flight (capital) → the type — it means "this parameter must be a Flight object."
    // flight (lowercase) → the variable name — just what we're calling that specific object inside this method.
    {
        if (flight != null)
        {
            flights.add(flight);
        }
    }

    // This takes a flight and adds it to the list, using flights.add(flight).
    // It checks the flight isn't null first, just to be safe.

    public Flight findFlightByNumber(String flightNumber)
    {
        for (Flight flight : flights)
        {
            if (flight.getFlightNumber().equalsIgnoreCase(flightNumber))
            {
                return flight;
            }
        }

        return null;
    }

    // This loops through every flight in the list, one by one, checking if its flight number matches what you typed.
    // If it finds a match, it returns that flight.
    // If it loops through everything and finds nothing, it returns null (meaning "not found").

    public String registerCustomer(String flightNumber)
    {
        if (findFlightByNumber(flightNumber) == null)
        {
            return "Registration failed. Flight was not found.";
        }

        if (findFlightByNumber(flightNumber).assignCustomer())
        {
            return "Customer registered successfully on flight " + flightNumber + ".";
        }

        return "Registration failed. No seats are available on flight " + flightNumber + ".";
    }

    // This first uses findFlightByNumber to locate the flight. If it doesn't exist, it sends back a "not found" message.
    // If it does exist, it tries to assign a seat to a customer and reports success or failure.

    public void listFlights()
    {
        boolean availableFlightFound = false;

        System.out.println();
        System.out.println("Available Flights");

        for (Flight flight : flights)
        {
            if (flight.getAvailableSeats() > 0)
            {
                System.out.println(flight);
                availableFlightFound = true;
            }
        }

        if (!availableFlightFound)
        {
            System.out.println("No flights with available seats were found.");
        }
    }

    // This loops through the list again, but this time it only prints flights that still have seats open.
    // If none do, it tells you so.
}
