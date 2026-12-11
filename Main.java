
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

class Booking {
    String meetingName;
    String room;
    LocalTime start;
    LocalTime end;

    Booking(String meetingName, String room,
            LocalTime start, LocalTime end) {
        this.meetingName = meetingName;
        this.room = room;
        this.start = start;
        this.end = end;
    }
}

public class Main {

    static ArrayList<Booking> bookings = new ArrayList<>();

    static String[] rooms = {"R1", "R2", "R3"};

    static boolean validRoom(String room) {
        for (String availableRoom : rooms) {
            if (availableRoom.equalsIgnoreCase(room)) {
                return true;
            }
        }
        return false;
    }

    static void bookMeeting(String name, String room,
                            LocalTime start, LocalTime end) {

        if (!validRoom(room)) {
            System.out.println("Invalid room. Choose R1, R2 or R3.");
            return;
        }

        if (!start.isBefore(end)) {
            System.out.println("End time must be after start time.");
            return;
        }

        for (Booking booking : bookings) {

            boolean sameRoom = booking.room.equalsIgnoreCase(room);

            boolean overlap =
                    start.isBefore(booking.end) &&
                    end.isAfter(booking.start);

            if (sameRoom && overlap) {
                System.out.println("Booking conflict detected!");
                System.out.println("Room " + room +
                        " is already booked during this time.");
                return;
            }
        }

        bookings.add(new Booking(name, room.toUpperCase(), start, end));

        System.out.println("Meeting booked successfully!");
    }

    static void displayBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        System.out.println("\n===== MEETING BOOKINGS =====");

        for (Booking booking : bookings) {
            System.out.println("\nMeeting: " + booking.meetingName);
            System.out.println("Room: " + booking.room);
            System.out.println("Start: " + booking.start);
            System.out.println("End: " + booking.end);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MEETING ROOM MANAGER =====");
            System.out.println("1. Book Meeting");
            System.out.println("2. View Bookings");
            System.out.println("3. View Available Rooms");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a number.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Meeting name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Meeting name cannot be empty.");
                        break;
                    }

                    System.out.print("Room (R1/R2/R3): ");
                    String room = sc.nextLine().trim();

                    try {
                        System.out.print("Start time (HH:mm): ");
                        LocalTime start = LocalTime.parse(sc.nextLine());

                        System.out.print("End time (HH:mm): ");
                        LocalTime end = LocalTime.parse(sc.nextLine());

                        bookMeeting(name, room, start, end);

                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid time format. Use HH:mm.");
                    }
                    break;

                case 2:
                    displayBookings();
                    break;

                case 3:
                    System.out.println("Available room IDs:");

                    for (String availableRoom : rooms) {
                        System.out.println(availableRoom);
                    }
                    break;

                case 4:
                    System.out.println("Exiting Meeting Manager...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}
