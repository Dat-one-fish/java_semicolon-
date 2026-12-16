import java.util.Scanner;

public class AsciiArtRenderer {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter drawing character: ");
        char symbol = input.next().charAt(0);

        char[][] picture = new char[7][7];

        for (int row = 0; row < 7; row++) {
            for (int column = 0; column < 7; column++) {
                picture[row][column] = ' ';
            }
        }

        for (int row = 0; row < 7; row++) {
            int width = row;
            if (row > 3) {
                width = 6 - row;
            }
            for (int column = 3 - width; column <= 3 + width; column++) {
                picture[row][column] = symbol;
            }
        }

        for (int row = 0; row < 7; row++) {
            for (int column = 0; column < 7; column++) {
                System.out.print(picture[row][column]);
            }
            System.out.println();
        }
    }
}
