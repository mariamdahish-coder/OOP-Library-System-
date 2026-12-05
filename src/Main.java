
import java.util.Scanner;

public class Main {

    public static int readInt(Scanner scanner, String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Library library = new Library();

        boolean running = true;

        while (running) {

            System.out.println("\n===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");

            int choice = readInt(scanner, "Enter choice: ");

            try {

                switch (choice) {

                    // Add Item
                    case 1:

                        System.out.println("\n===== Add New Item =====");
                        System.out.println("1. Book");
                        System.out.println("2. Magazine");
                        System.out.println("3. DVD");

                        int type = readInt(scanner, "Choose item type: ");

                        if (type < 1 || type > 3) {
                            System.out.println("Invalid item type.");
                            break;
                        }

                        System.out.print("Enter item title: ");
                        String title = scanner.nextLine();

                        if (type == 1) {

                            System.out.print("Enter author name: ");
                            String author = scanner.nextLine();

                            int pages = readInt(scanner, "Enter number of pages: ");

                            Book book = new Book(title, author, pages);

                            library.addItem(book);

                        } else if (type == 2) {

                            int issueNumber = readInt(scanner, "Enter issue number: ");

                            Magazine magazine = new Magazine(title, issueNumber);

                            library.addItem(magazine);

                        } else {

                            int runtime = readInt(scanner, "Enter DVD runtime in minutes: ");

                            DVD dvd = new DVD(title, runtime);

                            library.addItem(dvd);
                        }

                        break;


                    // Add Member
                    case 2:

                        System.out.println("\n===== Add New Member =====");

                        System.out.print("Enter member ID: ");
                        String memberId = scanner.nextLine();

                        System.out.print("Enter member name: ");
                        String name = scanner.nextLine();

                        int maxAllowed = readInt(scanner, "Enter maximum allowed items: ");

                        Member member = new Member(memberId, name, maxAllowed);

                        library.addMember(member);

                        break;


                    // Borrow Item
                    case 3:

                        System.out.println("\n===== Borrow Item =====");

                        System.out.print("Enter member ID: ");
                        String borrowMemberId = scanner.nextLine();

                        System.out.print("Enter item ID: ");
                        String borrowItemId = scanner.nextLine();

                        library.borrowItem(borrowMemberId, borrowItemId);

                        break;


                    // Return Item
                    case 4:

                        System.out.println("\n===== Return Item =====");

                        System.out.print("Enter member ID: ");
                        String returnMemberId = scanner.nextLine();

                        System.out.print("Enter item ID: ");
                        String returnItemId = scanner.nextLine();

                        library.returnItem(returnMemberId, returnItemId);

                        break;


                    // List Catalog
                    case 5:

                        library.listCatalog();

                        break;


                    // Report
                    case 6:

                        library.printReport();

                        break;


                    // Exit
                    case 7:

                        running = false;

                        System.out.println("Goodbye!");

                        break;


                    default:

                        System.out.println("Invalid choice. Try again.");
                }

            } catch (LibraryException | IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            }
        }

        scanner.close();
    }
}
