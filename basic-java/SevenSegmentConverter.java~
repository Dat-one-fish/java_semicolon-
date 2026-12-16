import java.util.Scanner;

public class SevenSegmentConverter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String bits = "";

        while (!bits.equals("q")) {
            System.out.print("Enter an 8-bit binary value (or q to quit): ");
            bits = input.next();

            if (bits.length() == 8) {
                char[][] display = new char[5][4];
                for (int row = 0; row < 5; row++) {
                    for (int column = 0; column < 4; column++) {
                        display[row][column] = ' ';
                    }
                }

                for (int column = 0; column < 4; column++) {
                    if (bits.charAt(7) == '1') {
                        display[0][column] = '#';
                    }
                    if (bits.charAt(1) == '1') {
                        display[2][column] = '#';
                    }
                    if (bits.charAt(4) == '1') {
                        display[4][column] = '#';
                    }
                }
                for (int row = 0; row <= 2; row++) {
                    if (bits.charAt(2) == '1') {
                        display[row][0] = '#';
                    }
                    if (bits.charAt(6) == '1') {
                        display[row][3] = '#';
                    }
                }
                for (int row = 2; row <= 4; row++) {
                    if (bits.charAt(3) == '1') {
                        display[row][0] = '#';
                    }
                    if (bits.charAt(5) == '1') {
                        display[row][3] = '#';
                    }
                }

                for (int row = 0; row < 5; row++) {
                    for (int column = 0; column < 4; column++) {
                        System.out.print(display[row][column]);
                    }
                    System.out.println();
                }
            } else if (!bits.equals("q")) {
                System.out.println("Please enter exactly 8 bits.");
            }
        }
    }
}
