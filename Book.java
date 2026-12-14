import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single book in the library system, storing its ID,
 * title, author, and associated keywords.
 *
 * @author Gage Boehmke
 * @email gdboehmke@mtu.edu
 * @version 1.0023984752394857
 * @date 12/14/2026
 * Class: CS1121
 */
public class Book {

    /** Unique numeric identifier for the book. */
    private int id;

    /** Title of the book. */
    private String title;

    /** Full name of the book's author. */
    private String author;

    /** List of descriptive keywords associated with the book. */
    private List<String> keywords;

    /**
     * Default constructor initializing an empty Book object.
     */
    public Book() {
        this.id = 0;
        this.title = "";
        this.author = "";
        this.keywords = new ArrayList<>();
    }

    /**
     * Constructs a Book with all fields specified.
     *
     * @param id       The unique integer ID of the book
     * @param title    The title of the book
     * @param author   The author of the book
     * @param keywords The list of keywords for the book
     */
    public Book(int id, String title, String author, List<String> keywords) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.keywords = (keywords != null) ? new ArrayList<>(keywords)
                : new ArrayList<>();
    }

    /**
     * Gets the book's unique ID.
     *
     * @return The book ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the book's unique ID.
     *
     * @param id The new book ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the book's title.
     *
     * @return The book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the book's title.
     *
     * @param title The new book title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the book's author.
     *
     * @return The author's name
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the book's author.
     *
     * @param author The new author's name
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Gets the list of keywords associated with the book.
     *
     * @return The list of keywords
     */
    public List<String> getKeywords() {
        return keywords;
    }

    /**
     * Sets the list of keywords associated with the book.
     *
     * @param keywords The new list of keywords
     */
    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }
}