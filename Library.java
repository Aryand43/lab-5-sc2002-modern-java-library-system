import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Library<T extends Book & Searchable> {
    private List<T> items;
    private Set<String> genres;
    private Map<String, List<T>> authors;

    public Library() {
        this.items = new ArrayList<>();
        this.genres = new HashSet<>();
        this.authors = new HashMap<>();
    }

    public void addItem(T item) {
        items.add(item);
        genres.add(item.getGenre());
        authors.computeIfAbsent(item.getAuthor(), k -> new ArrayList<>()).add(item);
    }

    public void removeItem(T item) {
        items.remove(item);
        // Note: Removing from genres and authors map would require more complex logic
        // to check if any other book by the same author or genre exists.
        // For simplicity, we'll leave it as is for now.
    }

    public List<T> getItems() {
        return items;
    }

    public List<T> filterBooksByGenre(String genre) {
        return items.stream()
                .filter(book -> book.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }

    public List<T> filterBooksByAuthor(String author) {
        return items.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public void displayAllBooks() {
        for (T item : items) {
            System.out.println(item);
        }
    }

    public List<T> searchBooks(String keyword) {
        return items.stream()
                .filter(book -> book.matches(keyword))
                .collect(Collectors.toList());
    }

    public String recommendBook(String category) {
        return switch (category.toLowerCase()) {
            case "fiction" -> "Try '1984' by George Orwell.";
            case "science" -> "Try 'A Brief History of Time' by Stephen Hawking.";
            case "biography" -> "Try 'A Beautiful Mind' by Sylvia Nasar.";
            default -> "Explore our diverse collection!";
        };
    }
}
