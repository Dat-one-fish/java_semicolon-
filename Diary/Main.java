import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Diary diary = null;
        while (diary == null) {
            try {
                System.out.print("Enter the diary owner's name: ");
                String ownerName = scanner.nextLine();
                diary = new Diary(ownerName);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        boolean running = true;
        while (running) {
            printMenu(diary);
            try {
                System.out.print("Choose an option: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        addEntry(diary, scanner);
                        break;
                    case 2:
                        showEntries(diary.getEntries());
                        break;
                    case 3:
                        viewEntry(diary, scanner);
                        break;
                    case 4:
                        editEntry(diary, scanner);
                        break;
                    case 5:
                        deleteEntry(diary, scanner);
                        break;
                    case 6:
                        showEntriesOnDate(diary, scanner);
                        break;
                    case 7:
                        searchEntries(diary, scanner);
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
            } catch (DateTimeException e) {
                System.out.println("Error: That is not a real date");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
        scanner.close();
    }

    private static void printMenu(Diary diary) {
        System.out.println();
        System.out.println("=== " + diary.getOwnerName() + "'s Diary ===");
        System.out.println("1. Add entry");
        System.out.println("2. Show all entries");
        System.out.println("3. View an entry");
        System.out.println("4. Edit an entry");
        System.out.println("5. Delete an entry");
        System.out.println("6. Show entries on a date");
        System.out.println("7. Search entries");
        System.out.println("0. Exit");
    }

    private static void addEntry(Diary diary, Scanner scanner) {
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Month (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Day: ");
        int day = scanner.nextInt();
        scanner.nextLine();
        LocalDate date = LocalDate.of(year, month, day);
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Content: ");
        String content = scanner.nextLine();
        DiaryEntry entry = diary.addEntry(date, title, content);
        System.out.println("Added: " + entry);
    }

    private static void showEntries(List<DiaryEntry> entries) {
        if (entries.isEmpty()) {
            System.out.println("No entries found.");
        }
        for (DiaryEntry entry : entries) {
            System.out.println(entry);
        }
    }

    private static void viewEntry(Diary diary, Scanner scanner) {
        System.out.print("Entry id: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        DiaryEntry entry = diary.findEntry(id);
        System.out.println(entry);
        System.out.println(entry.getContent());
    }

    private static void editEntry(Diary diary, Scanner scanner) {
        System.out.print("Entry id: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("New title: ");
        String newTitle = scanner.nextLine();
        System.out.print("New content: ");
        String newContent = scanner.nextLine();
        diary.editEntry(id, newTitle, newContent);
        System.out.println("Entry updated.");
    }

    private static void deleteEntry(Diary diary, Scanner scanner) {
        System.out.print("Entry id: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        diary.deleteEntry(id);
        System.out.println("Entry deleted.");
    }

    private static void showEntriesOnDate(Diary diary, Scanner scanner) {
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Month (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Day: ");
        int day = scanner.nextInt();
        scanner.nextLine();
        LocalDate date = LocalDate.of(year, month, day);
        showEntries(diary.getEntriesOnDate(date));
    }

    private static void searchEntries(Diary diary, Scanner scanner) {
        System.out.print("Keyword: ");
        String keyword = scanner.nextLine();
        showEntries(diary.searchEntries(keyword));
    }
}
