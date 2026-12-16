import java.util.Scanner;

public class AirlineReservationSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[][] seats = new char[6][4];
        for (int row = 0; row < 6; row++) {
            for (int column = 0; column < 4; column++) {
                seats[row][column] = 'O';
            }
        }

        int choice = 0;
        while (choice != 4) {
            System.out.println();
            System.out.println("AIRCRAFT FRONT");
            System.out.println("      A B   C D");
            for (int row = 0; row < 6; row++) {
                System.out.print("Row " + (row + 1) + " ");
                for (int column = 0; column < 4; column++) {
                    if (column == 2) {
                        System.out.print("  ");
                    }
                    System.out.print(seats[row][column] + " ");
                }
                System.out.println();
            }
            System.out.println("AIRCRAFT REAR");

            System.out.println();
            System.out.println("1. Reserve a seat");
            System.out.println("2. Cancel a reservation");
            System.out.println("3. Display seat statistics");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();

            if (choice == 1 || choice == 2) {
                System.out.print("Enter row number: ");
                int row = input.nextInt() - 1;
                System.out.print("Enter seat letter: ");
                int column = input.next().toUpperCase().charAt(0) - 'A';

                if (row < 0 || row > 5 || column < 0 || column > 3) {
                    System.out.println("That seat does not exist.");
                } else if (choice == 1 && seats[row][column] == 'X') {
                    System.out.println("Sorry, that seat is already reserved.");
                } else if (choice == 1) {
                    seats[row][column] = 'X';
                    System.out.println("Seat " + (row + 1) + (char) ('A' + column) + " has been reserved.");
                } else if (seats[row][column] == 'O') {
                    System.out.println("That seat is not reserved.");
                } else {
                    seats[row][column] = 'O';
                    System.out.println("Reservation cancelled.");
                }
            } else if (choice == 3) {
                int reserved = 0;
                for (int row = 0; row < 6; row++) {
                    for (int column = 0; column < 4; column++) {
                        if (seats[row][column] == 'X') {
                            reserved++;
                        }
                    }
                }
                System.out.println("Total seats: 24");
                System.out.println("Reserved seats: " + reserved);
                System.out.println("Available seats: " + (24 - reserved));
            }
        }
    }
}
