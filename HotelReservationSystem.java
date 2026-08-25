import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Room {
    private int roomNumber;
    private String category;
    private double pricePerNight;
    private boolean isAvailable;

    public Room(int roomNumber, String category, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.isAvailable = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}

class Booking {
    private String customerName;
    private Room room;
    private int nights;
    private double totalAmount;

    public Booking(String customerName, Room room, int nights) {
        this.customerName = customerName;
        this.room = room;
        this.nights = nights;
        this.totalAmount = room.getPricePerNight() * nights;
    }

    public void displayBookingDetails() {
        System.out.println("----------------------------------------");
        System.out.println("          BOOKING CONFIRMATION          ");
        System.out.println("----------------------------------------");
        System.out.println("Customer Name : " + customerName);
        System.out.println("Room Number   : " + room.getRoomNumber());
        System.out.println("Category      : " + room.getCategory());
        System.out.println("Duration      : " + nights + " Night(s)");
        System.out.printf("Total Cost    : $%.2f%n", totalAmount);
        System.out.println("Payment Status: PAID (Simulated)");
        System.out.println("----------------------------------------");
    }
}

public class HotelReservationSystem {
    private static List<Room> rooms = new ArrayList<>();
    private static List<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        initializeRooms();

        while (true) {
            System.out.println("\n========================================");
            System.out.println("       HOTEL RESERVATION SYSTEM         ");
            System.out.println("========================================");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Make a Reservation");
            System.out.println("3. Exit");
            System.out.print("Choose an option (1-3): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    displayAvailableRooms();
                    break;
                case 2:
                    makeReservation(scanner);
                    break;
                case 3:
                    System.out.println("Thank you for using Hotel Reservation System! Goodbye.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please select 1, 2, or 3.");
            }
        }
    }

    private static void initializeRooms() {
        rooms.add(new Room(101, "Standard", 80.0));
        rooms.add(new Room(102, "Standard", 80.0));
        rooms.add(new Room(201, "Deluxe", 150.0));
        rooms.add(new Room(202, "Deluxe", 150.0));
        rooms.add(new Room(301, "Suite", 250.0));
    }

    private static void displayAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        boolean found = false;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.printf("Room %d | Category: %-8s | Price/Night: $%.2f%n",
                        room.getRoomNumber(), room.getCategory(), room.getPricePerNight());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Sorry, no rooms are currently available.");
        }
    }

    private static void makeReservation(Scanner scanner) {
        System.out.print("\nEnter your name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        displayAvailableRooms();
        System.out.print("Enter Room Number to book: ");

        int roomNum;
        try {
            roomNum = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid room number format.");
            return;
        }

        Room selectedRoom = null;
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNum && room.isAvailable()) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Invalid Room Number or Room is already booked!");
            return;
        }

        System.out.print("Enter number of nights: ");
        int nights;
        try {
            nights = Integer.parseInt(scanner.nextLine());
            if (nights <= 0) {
                System.out.println("Nights must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input for nights.");
            return;
        }

        double totalAmount = selectedRoom.getPricePerNight() * nights;
        System.out.printf("Total Bill Amount: $%.2f%n", totalAmount);
        System.out.print("Proceed to payment? (yes/no): ");
        String paymentConfirm = scanner.nextLine().trim();

        if (paymentConfirm.equalsIgnoreCase("yes") || paymentConfirm.equalsIgnoreCase("y")) {
            selectedRoom.setAvailable(false);
            Booking booking = new Booking(name, selectedRoom, nights);
            bookings.add(booking);
            System.out.println("\nPayment Successful!");
            booking.displayBookingDetails();
        } else {
            System.out.println("Booking cancelled.");
        }
    }
}