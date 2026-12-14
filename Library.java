import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner; // I love importing things! What are tarrifs?
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Gage Boehmke
 * @email gdboehmke@mtu.edu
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
     * Reads book data from the specified file and adds them to the library.
     *
     * @param filename The path or name of the file to read
     */
    public void loadBooks(String filename) {
        try (Scanner fileScanner = new Scanner(new File(filename))) {
            if (!fileScanner.hasNextLine()) {
                return;
            }
            int count = Integer.parseInt(fileScanner.nextLine().trim());
            for (int i = 0; i < count; i++) {
                int id = Integer.parseInt(fileScanner.nextLine().trim());
                String title = fileScanner.nextLine();
                String author = fileScanner.nextLine();
                String keywordLine = fileScanner.nextLine();

                List<String> keywords = new ArrayList<>(
                        Arrays.asList(keywordLine.split(",")));
                Book book = new Book(id, title, author, keywords);
                this.books.add(book);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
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
    /**
     * Returns a list of every unique keyword used across all books.
     *
     * @return A list of unique keywords
     */
    public List<String> getAllKeywords() {
        Set<String> uniqueKeywords = new HashSet<>();
        for (Book currentBook : this.books) {
            uniqueKeywords.addAll(currentBook.getKeywords());
        }
        return new ArrayList<>(uniqueKeywords);
    }
    /**
     * Returns a list of all books written by the specified author.
     *
     * @param author The author's full name (case-insensitive)
     * @return A list of matching books
     */
    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> matches = new ArrayList<>();
        if (author == null) {
            return matches;
        }
        for (Book currentBook : this.books) {
            if (currentBook.getAuthor().equalsIgnoreCase(author)) {
                matches.add(currentBook);
            }
        }
        return matches;
    }
    
    /**
     * Returns a list of all books associated with the given keyword.
     *
     * @param keyword The keyword to search for (case-insensitive)
     * @return A list of matching books
     */
    public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> matches = new ArrayList<>();
        if (keyword == null) {
            return matches;
        }
        for (Book currentBook : this.books) {
            for (String kw : currentBook.getKeywords()) {
                if (kw.equalsIgnoreCase(keyword)) {
                    matches.add(currentBook);
                    break;
                }
            }
        }
        return matches;
    }
    /**
     * Returns a list of all books whose title contains the search term.
     *
     * @param title The search string to look for in titles (case-insensitive)
     * @return A list of matching books
     */
    public List<Book> getAllBooksWithTitleLike(String title) {
        List<Book> matches = new ArrayList<>();
        if (title == null) {
            return matches;
        }
        String searchLower = title.toLowerCase();
        for (Book currentBook : this.books) {
            if (currentBook.getTitle().toLowerCase().contains(searchLower)) {
                matches.add(currentBook);
            }
        }
        return matches;
    }
}