package bookcatalog;

// One book in the catalog of the classes.Book Review Platform.
// Tasks 2 and 3: finish this class until BookTest is green.
public class Book {
    // Task 3: a static field that holds the id for the next new book, starting at 1

    // Task 2: private fields for id, title, author, genre and year

    private static int nextId = 1;
    private int    id;
    private String title;
    private String author;
    private String genre;
    private int    year;

    public Book(String title, String author, String genre, int year) {
        this.id = nextId++;

        if (title == null || title.isBlank())
        {
            this.title = "Untitled";
        }
        else
        {
            this.title = title;
        }
        this.author = author;
        this.genre = genre;
        setYear(year);
    }

    // Task 3: how many books were created so far
    public static int getCreatedCount() {
        return nextId - 1;
    }

    public int getId() {
        return id;
    }

    public static int getNextId() {
        return nextId;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getYear() {
        return year;
    }

    public String getTitle() {
        return title;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public static void setNextId(int nextId) {
        Book.nextId = nextId;
    }

    // Accepts only years from 1450 to 2100. Anything else is ignored.
    public void setYear(int year) {
        if (year >= 1450 && year <= 2100)
        {
            this.year = year;
        }
    }

    // true when this book was published before the other book
    public boolean isOlderThan(Book other) {
        return this.year < other.year;
    }

    // Format:  #1 Dune by Frank Herbert (1965), Science fiction

    @Override
    public String toString() {
        return "#" + (id) + " " + title + " by " + author + " (" + year + "), " + genre;
    }
}
