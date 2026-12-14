import java.util.ArrayList;
import java.util.List;

/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Gage Boehmke
 * @email gboehmke@mtu.edu
 * @version 1.00458928475
 * @date 12/14/2026
 *       Class: CS1121
 */
public class Library {

    /** The list of books stored in the library. */
    private List<Book> books;

    /**
     * Default constructor initializing an empty library.
     */
    public Library() {
        this.books = new ArrayList<>();
    }

    /**
     * Constructs a Library containing a copy of the provided list of books.
     *
     * @param books The initial list of books to copy into the library
     */
    public Library(List<Book> books) {
        if (books != null) {
            this.books = new ArrayList<>(books);
        } else {
            this.books = new ArrayList<>();
        }
    }

    /**
     * Returns a copy of the list of all books in the library.
     *
     * @return A new List containing all books in the library
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(this.books);
    }

    /**
     * Removes the specified book from the library.
     *
     * @param book The book to remove
     */
    public void removeBook(Book book) {
        this.books.remove(book);
    }

    /**
     * Finds and returns the book with the matching ID.
     *
     * @param id The unique ID of the book to find
     * @return The matching Book, or null if not found
     */
    public Book getBookById(int id) {
        for (Book currentBook : this.books) {
            if (currentBook.getId() == id) {
                return currentBook;
            }
        }
        return null;
    }
}