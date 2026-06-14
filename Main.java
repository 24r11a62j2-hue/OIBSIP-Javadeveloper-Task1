import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        if (!Login.login()) {
            return;
        }

        while (true) {
            System.out.println("\n===== ONLINE RESERVATION SYSTEM =====");

            System.out.println("1. Add Reservation");
            System.out.println("2. View Reservations");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Reservation.addReservation();
                    break;

                case 2:
                    Reservation.viewReservations();
                    break;

                case 3:
                    Cancellation.cancelReservation();
                    break;

                case 4:
                    System.out.println("Thank You");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
