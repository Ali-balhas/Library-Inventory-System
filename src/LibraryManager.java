import java.util.*;
import java.util.stream.Collectors;

public class LibraryManager {
    private Set<Book> books = new HashSet<>();
    private Map<String, Integer> genreCounts = new HashMap<>();


    public void addBook(Book b) {
        if (books.add(b)) {
            genreCounts.put(b.getGenre(), genreCounts.getOrDefault(b.getGenre(), 0) + 1);
        }

    }

    public void removeBook(Book b) {
        if (books.remove(b)) {
            genreCounts.put(b.getGenre(), genreCounts.get(b.getGenre()) - 1);
            if (genreCounts.get(b.getGenre()) == 0) {
                genreCounts.remove(b.getGenre());
            }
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

    public List<Book> sort(String option) {
//        option = option.toLowerCase();
        return books.stream().sorted((b1, b2) -> {

            return switch (option.toLowerCase()) {
                case "title" -> b1.getTitle().compareToIgnoreCase(b2.getTitle());
                case "author" -> b1.getAuthor().compareToIgnoreCase(b2.getAuthor());
                case "year" -> Integer.compare(b1.getYear(), b2.getYear());
                default -> 0;
            };
        }).collect(Collectors.toList());


    }

}