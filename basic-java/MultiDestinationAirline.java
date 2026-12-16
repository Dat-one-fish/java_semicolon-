import java.util.Scanner;

public class MultiDestinationAirline {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] flightNumbers = {"SC101", "SC202", "SC303"};
        String[] destinations = {"Abuja", "Port Harcourt", "Enugu"};

        char[][][] seats = new char[3][][];
        seats[0] = new char[4][4];
        seats[1] = new char[5][4];
        seats[2] = new char[6][4];

        for (int flight = 0; flight < 3; flight++) {
            for (int row = 0; row < seats[flight].length; row++) {
                for (int seat = 0; seat < seats[flight][row].length; seat++) {
                    seats[flight][row][seat] = 'O';
                }
            }
        }

        int flightChoice = -1;
        while (flightChoice != 0) {
            System.out.println();
            System.out.println("====================================");
            System.out.println(" AIRLINE RESERVATION SYSTEM");
            System.out.println("====================================");
            System.out.println("Flights from Lagos");
            for (int flight = 0; flight < 3; flight++) {
                int total = seats[flight].length * seats[flight][0].length;
                System.out.println((flight + 1) + ". " + destinations[flight] + " " + flightNumbers[flight]
                        + " (" + total + " seats)");
            }
            System.out.println("0. Exit");
            System.out.print("Choose your destination: ");
            flightChoice = input.nextInt();

            if (flightChoice >= 1 && flightChoice <= 3) {
                char[][] grid = seats[flightChoice - 1];

                int action = 0;
                while (action != 3) {
                    System.out.println();
                    System.out.println("Flight: " + flightNumbers[flightChoice - 1]
                            + " Destination: " + destinations[flightChoice - 1]);
                    System.out.print("      ");
                    for (int seat = 0; seat < grid[0].length; seat++) {
                        System.out.print((seat + 1) + " ");
                    }
                    System.out.println();
                    for (int row = 0; row < grid.length; row++) {
                        System.out.print("Row " + (row + 1) + " ");
                        for (int seat = 0; seat < grid[row].length; seat++) {
                            System.out.print(grid[row][seat] + " ");
                        }
                        System.out.println();
                    }

                    System.out.println();
                    System.out.println("1. Reserve a seat");
                    System.out.println("2. View flight statistics");
                    System.out.println("3. Back");
                    System.out.print("Choose an option: ");
                    action = input.nextInt();

                    if (action == 1) {
                        System.out.print("Enter row number: ");
                        int row = input.nextInt() - 1;
                        System.out.print("Enter seat number: ");
                        int seat = input.nextInt() - 1;

                        if (row < 0 || row >= grid.length || seat < 0 || seat >= grid[0].length) {
                            System.out.println("That seat does not exist.");
                        } else if (grid[row][seat] == 'X') {
                            System.out.println("Sorry, that seat is already reserved.");
                        } else {
                            grid[row][seat] = 'X';
                            System.out.println("Seat reserved successfully!");
                        }
                    } else if (action == 2) {
                        int total = grid.length * grid[0].length;
                        int reserved = 0;
                        for (int row = 0; row < grid.length; row++) {
                            for (int seat = 0; seat < grid[row].length; seat++) {
                                if (grid[row][seat] == 'X') {
                                    reserved++;
                                }
                            }
                        }
                        System.out.println("Total seats: " + total);
                        System.out.println("Reserved seats: " + reserved);
                        System.out.println("Available seats: " + (total - reserved));
                        System.out.println("Percentage reserved: " + (reserved * 100 / total) + "%");
                    }
                }
            }
        }
    }
}
