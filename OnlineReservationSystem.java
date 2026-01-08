package reservation;
import java.util.*;

public class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, Reservation> reservations = new HashMap<>();
    static int pnrCounter = 1001;

    public static void main(String[] args) {

        System.out.println("===== ONLINE RESERVATION SYSTEM =====");

        if (!login()) {
            System.out.println("Invalid Login! Exiting...");
            return;
        }

        while (true) {
            System.out.println("\n1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    reservation();
                    break;
                case 2:
                    cancellation();
                    break;
                case 3:
                    System.out.println("Thank You!");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static boolean login() {
        System.out.print("Enter Username: ");
        String user = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        return user.equals("admin") && pass.equals("1234");
    }

    static void reservation() {
        System.out.println("\n--- Reservation Form ---");

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Train Number: ");
        int trainNo = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Train Name: ");
        String trainName = sc.nextLine();

        System.out.print("Enter Class Type: ");
        String classType = sc.nextLine();
        sc.nextLine();

        System.out.print("Enter Journey Date: ");
        String date = sc.nextLine();

        System.out.print("From Place: ");
        String from = sc.nextLine();

        System.out.print("To Destination: ");
        String to = sc.nextLine();

        int pnr = pnrCounter++;

        Reservation r = new Reservation(pnr, name, trainNo, trainName,
                classType, date, from, to);

        reservations.put(pnr, r);

        System.out.println("\nReservation Successful!");
        System.out.println("Your PNR Number is: " + pnr);
    }

    static void cancellation() {
        System.out.print("\nEnter PNR Number: ");
        int pnr = sc.nextInt();

        if (reservations.containsKey(pnr)) {
            System.out.println("\nReservation Details:");
            System.out.println(reservations.get(pnr));

            System.out.print("Confirm Cancellation (yes/no): ");
            String confirm = sc.next();

            if (confirm.equalsIgnoreCase("yes")) {
                reservations.remove(pnr);
                System.out.println("Ticket Cancelled Successfully!");
            } else {
                System.out.println("Cancellation Aborted.");
            }
        } else {
            System.out.println("Invalid PNR Number!");
        }
    }
}
