import java.util.ArrayList;
import java.util.Scanner;

public class LibraryBookSystem {

    // Method to view all books
    public static void viewBooks(ArrayList<String> books) {
        System.out.println("\n Available Books:");
        if (books.isEmpty()) {
            System.out.println("No books available in the library!");
        } else {
            for (int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". " + books.get(i));
            }
        }
        System.out.println();
    }

    // Method to add a new book
    public static void addBook(ArrayList<String> books, Scanner sc) {
        sc.nextLine(); // consume leftover newline
        System.out.print("Enter book name to add: ");
        String newBook = sc.nextLine();

        books.add(newBook);
        System.out.println(" '" + newBook + "' added successfully!\n");
    }

    // Method to search for a book
    public static void searchBook(ArrayList<String> books, Scanner sc) {
        sc.nextLine(); // consume leftover newline
        System.out.print("Enter the book name to search: ");
        String bookToFind = sc.nextLine();

        boolean found = false;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).equalsIgnoreCase(bookToFind)) {
                System.out.println(" Book found at position: " + (i + 1));
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(" Book not found!");
        }
        System.out.println();
    }

    // Method to remove a book
    public static void removeBook(ArrayList<String> books, Scanner sc) {
        sc.nextLine(); // consume leftover newline
        System.out.print("Enter the book name to remove: ");
        String bookToRemove = sc.nextLine();

        boolean removed = false;
        for(int i=0;i<books.size();i++){
            if(books.get(i).equalsIgnoreCase(bookToRemove)){
                books.remove(i);
                removed = true;
                System.out.println(bookToRemove + " remove successfully!");
                break;
            }
        }

        if(!removed){
            System.out.println("Book not found in the list!");
        } 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> books = new ArrayList<>();

        // Preload some books
        books.add("Data Structures in Java");
        books.add("Introduction to Algorithms");
        books.add("Clean Code");
        books.add("Java Programming Basics");
        books.add("Effective Java");

        while (true) {
            System.out.println("------ Library Menu ------");
            System.out.println("1 -> View All Books");
            System.out.println("2 -> Add a New Book");
            System.out.println("3 -> Search for a Book");
            System.out.println("4 -> Remove a Book");
            System.out.println("5 -> Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewBooks(books);
                    break;
                case 2:
                    addBook(books, sc);
                    break;
                case 3:
                    searchBook(books, sc);
                    break;
                case 4:
                    removeBook(books, sc);
                    break;
                case 5:
                    System.out.println(" Exiting Library System. Thank you!");
                    sc.close();
                    return;
                default:
                    System.out.println(" Invalid choice! Please try again.\n");
            }
        }
    }
}
