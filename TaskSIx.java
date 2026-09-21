public class TaskSix {
    public static void main(String[] args) {
        for (int number = 1; number <= 10; number++) {
            if ((number % 4) == 0) {
                System.out.print(number ^ 1);
                System.out.print(number ^ 2);
                System.out.print(number ^ 3);
                System.out.print(number ^ 4);
                System.out.print(number ^ 5);
                System.out.print(" ");
            }
        }
    }
}
