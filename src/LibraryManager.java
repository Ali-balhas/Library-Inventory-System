import java.util.*;
import java.util.stream.Collectors;

public class LibraryManager {
    public static LibraryManager library ;

    public static LibraryManager instance(){
        synchronized (LibraryManager.class){
            if(library == null){
                synchronized (LibraryManager.class) {
                library = new LibraryManager();
                }
                }
            }
            return library;
        }

    private final Set<Book> books = new HashSet<>();
    private final Map<String, Integer> genreCounts = new HashMap<>();


    private void incrementGenreStats(String genre) {

        Integer currentGenreCount = genreCounts.getOrDefault(genre, 0);
        int incrementedCount = currentGenreCount + 1;
        genreCounts.put(genre, incrementedCount);
    }

    private void decrementGenreStats(String genre) {

        Integer currentGenreCount = genreCounts.getOrDefault(genre, 0);
        int decrementedCount = currentGenreCount - 1;
        genreCounts.put(genre, decrementedCount);
    }

    public void addBook(Book b) {
        boolean didAdd = books.add(b);
        if (didAdd) {
            incrementGenreStats(b.getGenre());
        }

    }

    public void removeBook(Book b) {
        boolean didRemove = books.remove(b);
        if (didRemove) {
            decrementGenreStats(b.getGenre());

        }
    }

    public void updateBook(Book old, Book updated) {
        if (books.contains(old)) {
            removeBook(old);
           addBook(updated);

        } else
            System.out.println("book not found");
    }

    public Map<String, Integer> getGenreCountMap() {
        return genreCounts;
    }

    public List<Book> searchByTitle(String title) {
        return books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .collect(Collectors.toList());
    }

    public List<Book> searchByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public List<Book> searchByGenre(String genre) {
        return books.stream()
                .filter(b -> b.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }

    public List<Book> sort(SortOption option) {
//        option = option.toLowerCase();
        return books.stream().sorted((b1, b2) -> {

            return switch (option) {
                case TITLE -> b1.getTitle().compareToIgnoreCase(b2.getTitle());
                case AUTHOR -> b1.getAuthor().compareToIgnoreCase(b2.getAuthor());
                case YEAR -> Integer.compare(b1.getYear(), b2.getYear());

            };
        }).collect(Collectors.toList());


    }

    public  void bookCountByGenre() {
        Map<String, Integer> counts = library.getGenreCountMap();
        if (counts.isEmpty()) System.out.println("No books in library.");
        else counts.forEach((g, c) -> System.out.println(g + ": " + c));
    }

    public  void sortBooks(Scanner sc) {
        System.out.print("Sort by (title/author/year): ");
        String input = sc.nextLine().trim().toUpperCase();
        SortOption option = SortOption.valueOf(input);
        List<Book> sorted = library.sort(option);
        sorted.forEach(System.out::println);
    }

    public  void searchGenre(Scanner sc) {
        System.out.print("Enter genre to search: ");
        String genre = sc.nextLine();
        List<Book> results = library.searchByGenre(genre);
        if (results.isEmpty()) System.out.println("No books found.");
        else results.forEach(System.out::println);
    }

    public  void searchBookAuthor(Scanner sc) {
        System.out.print("Enter author to search: ");
        String author = sc.nextLine();
        List<Book> results = library.searchByAuthor(author);
        if (results.isEmpty()) System.out.println("No books found.");
        else results.forEach(System.out::println);
    }

    public  void searchBookTitle(Scanner sc) {
        System.out.print("Enter title to search: ");
        String title = sc.nextLine();
        List<Book> results = library.searchByTitle(title);
        if (results.isEmpty()) System.out.println("No books found.");
        else results.forEach(System.out::println);
    }

    public  void updateBook(Scanner sc) {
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

    public  UserAction readChoice(Scanner sc) {
        int choice;
        try {
            choice = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
            return null;
        }
        return Arrays.stream(UserAction.values()).filter(v -> v.getAction().code()==choice).findFirst().orElse(null);
    }

    public  void removeBook(Scanner sc) {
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

    public  void addBook(Scanner sc) {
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

    public  void printMenu() {
        System.out.println("\n=== Library Menu ===");
        UserAction[] userActions = UserAction.values();
        for (UserAction userAction : userActions) {
            Action action = userAction.getAction();
            System.out.println(action.code() +" - " + action.message());
        }

        System.out.print("Choose an option: ");
    }

}