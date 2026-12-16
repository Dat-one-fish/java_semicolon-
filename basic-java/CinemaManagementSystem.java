import java.util.Scanner;

public class CinemaManagementSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] movies = {"The Lion Adventure", "Space Explorers", "Mystery at Midnight"};

        char[][][] seats = new char[3][][];
        seats[0] = new char[4][5];
        seats[1] = new char[5][6];
        seats[2] = new char[6][4];

        for (int movie = 0; movie < 3; movie++) {
            for (int row = 0; row < seats[movie].length; row++) {
                for (int seat = 0; seat < seats[movie][row].length; seat++) {
                    seats[movie][row][seat] = 'O';
                }
            }
        }

        int movieChoice = -1;
        while (movieChoice != 0) {
            System.out.println();
            System.out.println("CINEMA MANAGEMENT");
            for (int movie = 0; movie < 3; movie++) {
                int total = seats[movie].length * seats[movie][0].length;
                System.out.println((movie + 1) + ". " + movies[movie] + " (" + total + " seats)");
            }
            System.out.println("0. Exit");
            System.out.print("Choose a movie: ");
            movieChoice = input.nextInt();

            if (movieChoice >= 1 && movieChoice <= 3) {
                char[][] grid = seats[movieChoice - 1];

                int action = 0;
                while (action != 3) {
                    System.out.println();
                    System.out.println("Movie: " + movies[movieChoice - 1]);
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
                    System.out.println("2. View statistics");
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
