import java.util.InputMismatchException;
import java.util.Scanner;

public class MainApplication {

    private static final Diaries diaries = new Diaries();
    private static Diary diary;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            printMainMenu();
            try {
                System.out.print("Choose an option: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        createDiary(scanner);
                        break;
                    case 2:
                        openDiary(scanner);
                        break;
                    case 3:
                        deleteDiary(scanner);
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Please choose a number from the menu.");
                }
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Error: Please enter a number");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println();
        System.out.println("=== Diaries ===");
        System.out.println("1. Create a diary");
        System.out.println("2. Open a diary");
        System.out.println("3. Delete a diary");
        System.out.println("0. Exit");
    }

    private static void createDiary(Scanner scanner) {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        diaries.add(username, password);
        System.out.println("Diary created for " + username.trim());
    }

    private static void openDiary(Scanner scanner) {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        diary = diaries.findByUsername(username);
        diary.unlockDiary(password);
        System.out.println("Welcome, " + diary.getUsername() + "!");
        runDiaryMenu(scanner);
        diary.lockDiary();
        diary = null;
        System.out.println("Diary locked.");
    }

    private static void deleteDiary(Scanner scanner) {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        diaries.delete(username, password);
        System.out.println("Diary deleted.");
    }

    private static void runDiaryMenu(Scanner scanner) {
        boolean open = true;
        while (open) {
            printDiaryMenu();
            try {
                System.out.print("Choose an option: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        createEntry(scanner);
                        break;
                    case 2:
                        showEntries();
                        break;
                    case 3:
                        viewEntry(scanner);
                        break;
                    case 4:
                        updateEntry(scanner);
                        break;
                    case 5:
                        deleteEntry(scanner);
                        break;
                    case 0:
                        open = false;
                        break;
                    default:
                        System.out.println("Please choose a number from the menu.");
                }
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Error: Please enter a number");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printDiaryMenu() {
        System.out.println();
        System.out.println("=== " + diary.getUsername() + "'s Diary ===");
        System.out.println("1. Create entry");
        System.out.println("2. Show all entries");
        System.out.println("3. View an entry");
        System.out.println("4. Update an entry");
        System.out.println("5. Delete an entry");
        System.out.println("0. Lock diary and go back");
    }

    private static void createEntry(Scanner scanner) {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Body: ");
        String body = scanner.nextLine();
        diary.createEntry(title, body);
        System.out.println("Entry created.");
    }

    private static void showEntries() {
        if (diary.getEntries().isEmpty()) {
            System.out.println("No entries yet.");
        }
        for (Entry entry : diary.getEntries()) {
            System.out.println(entry);
        }
    }

    private static void viewEntry(Scanner scanner) {
        System.out.print("Entry id: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Entry entry = diary.findEntryById(id);
        System.out.println(entry);
        System.out.println(entry.getBody());
    }

    private static void updateEntry(Scanner scanner) {
        System.out.print("Entry id: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("New title: ");
        String newTitle = scanner.nextLine();
        System.out.print("New body: ");
        String newBody = scanner.nextLine();
        diary.updateEntry(id, newTitle, newBody);
        System.out.println("Entry updated.");
    }

    private static void deleteEntry(Scanner scanner) {
        System.out.print("Entry id: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        diary.deleteEntry(id);
        System.out.println("Entry deleted.");
    }
}
