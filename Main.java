import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Library<Book> library = new Library<>();

        // Test Case 1: Adding Books to the Library
        System.out.println("\nTest Case 1: Adding Books to the Library");
        Book book1 = new Book("1984", "George Orwell", "Fiction", 1949);
        Book book2 = new Book("A Brief History of Time", "Stephen Hawking", "Science", 1988);
        library.addItem(book1);
        library.addItem(book2);
        System.out.println("Library contains " + library.getItems().size() + " books.");

        // Test Case 2: Filtering Books by Genre
        System.out.println("\nTest Case 2: Filtering Books by Genre");
        List<Book> fictionBooks = library.filterBooksByGenre("Fiction");
        System.out.println("List of books:");
        fictionBooks.forEach(System.out::println);

        // Test Case 3: Filtering Books by Author
        System.out.println("\nTest Case 3: Filtering Books by Author");
        List<Book> hawkingBooks = library.filterBooksByAuthor("Stephen Hawking");
        System.out.println("List of books:");
        hawkingBooks.forEach(System.out::println);

        // Test Case 4: Searching Books by Keyword
        System.out.println("\nTest Case 4: Searching Books by Keyword");
        List<Book> searchResults = library.searchBooks("Time");
        System.out.println("List of books:");
        searchResults.forEach(System.out::println);

        // Test Case 5: Add new book and Sort by Title
        System.out.println("\nTest Case 5: Add new book and Sort by Title");
        Book book3 = new Book("A Beautiful Mind", "Sylvia Nasar", "Biography", 1998);
        library.addItem(book3);
        System.out.println("Sorted Order by Title:");
        library.getItems().stream()
                .sorted(Comparator.comparing(Book::getTitle))
                .forEach(book -> System.out.println("\"" + book.getTitle() + "\""));

        // Test Case 6: Providing Recommendations
        System.out.println("\nTest Case 6: Providing Recommendations");
        System.out.println("Recommendation: " + library.recommendBook("Science"));

        // Test Case 7: Borrower Operations - Borrow a book
        System.out.println("\nTest Case 7: Borrower Operations - Borrow a book");
        Borrower alice = new Borrower("Alice");
        alice.borrowBook("1984");
        System.out.println("Borrower details:");
        System.out.println(alice);

        // Test Case 8: Returning a Book
        System.out.println("\nTest Case 8: Returning a Book");
        alice.returnBook("1984");
        System.out.println("Borrower details:");
        System.out.println(alice);
    }
}
