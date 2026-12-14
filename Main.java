/**
 * Sandbox class for testing Library file loading and search methods.
 *
 * @author Gage Boehmke
 * @version 3.141592653589793 //I'm hungry.
 * Class: CS1121
 */
public class Main {

    /**
     * Loads librarybooks.txt and prints summary stats to verify parsing.
     *
     * @param args Command-line arguments (unused)
     */
    public static void main(String[] args) {
        Library lib = new Library();
        lib.loadBooks("librarybooks.txt");

        System.out.println("Loaded books: " + lib.getAllBooks().size());
        System.out.println("Total unique keywords: "
                + lib.getAllKeywords().size());
        if (!lib.getAllBooks().isEmpty()) {
            Book first = lib.getAllBooks().get(0);
            System.out.println("First book: " + first.getTitle()
                    + " by " + first.getAuthor());
        }
    }
}