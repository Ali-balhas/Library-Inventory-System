import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryManager library = new LibraryManager();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add book");
            System.out.println("2. Remove book");
            System.out.println("3. Update book");
            System.out.println("4. Search by title");
            System.out.println("5. Search by author");
            System.out.println("6. Search by genre");
            System.out.println("7. Sort books");
            System.out.println("8. Show genre counts");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter genre: ");
                    String genre = sc.nextLine();
                    System.out.print("Enter year: ");
                    int year = Integer.parseInt(sc.nextLine());

                    Book book = new Book(title, author, year, genre);
                    library.addBook(book);
                    System.out.println("Book added successfully!");
                }
                case 2 -> {
                    System.out.print("Enter title of book to remove: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author of book to remove: ");
                    String author = sc.nextLine();

                    List<Book> found = library.searchByTitle(title);
                    Book toRemove = found.stream()
                            .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                            .findFirst()
                            .orElse(null);

                    if (toRemove != null) {
                        library.removeBook(toRemove);
                        System.out.println("Book removed successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }
                }
                case 3 -> {
                    System.out.print("Enter title of book to update: ");
                    String oldTitle = sc.nextLine();
                    System.out.print("Enter author of book to update: ");
                    String oldAuthor = sc.nextLine();

                    List<Book> found = library.searchByTitle(oldTitle);
                    Book oldBook = found.stream()
                            .filter(b -> b.getAuthor().equalsIgnoreCase(oldAuthor))
                            .findFirst()
                            .orElse(null);

                    if (oldBook != null) {
                        System.out.print("Enter new title: ");
                        String newTitle = sc.nextLine();
                        System.out.print("Enter new author: ");
                        String newAuthor = sc.nextLine();
                        System.out.print("Enter new genre: ");
                        String newGenre = sc.nextLine();
                        System.out.print("Enter new year: ");
                        int newYear = Integer.parseInt(sc.nextLine());

                        Book updatedBook = new Book(newTitle, newAuthor, newYear, newGenre);
                        library.updateBook(oldBook, updatedBook);
                        System.out.println("Book updated successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }
                }
                case 4 -> {
                    System.out.print("Enter title to search: ");
                    String title = sc.nextLine();
                    List<Book> results = library.searchByTitle(title);
                    if (results.isEmpty()) System.out.println("No books found.");
                    else results.forEach(System.out::println);
                }
                case 5 -> {
                    System.out.print("Enter author to search: ");
                    String author = sc.nextLine();
                    List<Book> results = library.searchByAuthor(author);
                    if (results.isEmpty()) System.out.println("No books found.");
                    else results.forEach(System.out::println);
                }
                case 6 -> {
                    System.out.print("Enter genre to search: ");
                    String genre = sc.nextLine();
                    List<Book> results = library.searchByGenre(genre);
                    if (results.isEmpty()) System.out.println("No books found.");
                    else results.forEach(System.out::println);
                }
                case 7 -> {
                    System.out.print("Sort by (title/author/year): ");
                    String option = sc.nextLine();
                    List<Book> sorted = library.sort(option);
                    sorted.forEach(System.out::println);
                }
                case 8 -> {
                    Map<String, Integer> counts = library.getGenreCountMap();
                    if (counts.isEmpty()) System.out.println("No books in library.");
                    else counts.forEach((g, c) -> System.out.println(g + ": " + c));
                }
                case 9 -> {
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                }
                default -> System.out.println("Invalid option! Try again.");
            }
        }

        sc.close();
    }
}
