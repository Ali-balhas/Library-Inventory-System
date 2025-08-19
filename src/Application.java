
import java.util.Scanner;

public class Application {
//    private static final    LibraryManager library = new LibraryManager(); // should be here not in the main
        private static final LibraryManager library = LibraryManager.instance();
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            library.printMenu();

            UserAction action = library.readChoice(sc);
            if (action == null) continue;

            switch (action) {
                case ADD_BOOK -> library.addBook(sc);
                case REMOVE_BOOK -> library.removeBook(sc);
                case UPDATE_BOOK -> library.updateBook(sc);
                case SEARCH_BOOK_BY_TITLE -> library.searchBookTitle(sc);
                case SEARCH_BOOK_BY_AUTHOR -> library.searchBookAuthor(sc);
                case SEARCH_BOOK_BY_GENRE -> library.searchGenre(sc);
                case SORT_BOOKS -> library.sortBooks(sc);
                case COUNT_BOOKS_BY_GENRE -> library.bookCountByGenre();
                case EXIT -> {
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                }
                default -> System.out.println("Invalid option! Try again.");
            }
        }

        sc.close();
    }


}
