import java.util.Arrays;
import java.util.List;

/**
 * Sandbox class for testing Book and Library methods.
 *
 * @author Gage Boehmke
 * @version 1.0
 * Class: CS1121
 */
public class Main {

    /**
     * Entry point to test Book and Library functionality.
     *
     * @param args Command-line arguments (unused)
     */
    public static void main(String[] args) {
        // 1. Create two fake books by hand (using the sample data from the prompt)
        Book b1 = new Book(1, "The Hitchhiker's Guide to the Galaxy",
                "Douglas Adams", Arrays.asList("Science Fiction", "Comedy"));
        Book b2 = new Book(2, "Dune",
                "Frank Herbert", Arrays.asList("Science Fiction", "Novel"));

        // 2. Put them in a list and pass it into a new Library
        List<Book> starterList = Arrays.asList(b1, b2);
        Library lib = new Library(starterList);

        // 3. Test getAllBooks()
        System.out.println("Total books: " + lib.getAllBooks().size());

        // 4. Test getBookById()
        Book found = lib.getBookById(2);
        System.out.println("Book ID 2 is: " + found.getTitle());

        System.out.println("Keywords: " + lib.getAllKeywords());
        System.out.println("Sci-Fi count: "
                + lib.getAllBooksWithKeyword("science fiction").size());

        // 5. Test removeBook()
        lib.removeBook(b1);
        System.out.println("After removing book 1, total is: "
                + lib.getAllBooks().size());
    }
}