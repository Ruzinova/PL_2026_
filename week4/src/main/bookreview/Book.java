package bookreview;

import java.util.Objects;

// One book in the catalog of the classes.Week04main.Book Week04main.Review Platform.
public class Book {
    private static int nextId = 1;

    private int id;
    private String title;
    private String author;
    private String genre;
    private int year;

    public Book(String title, String author, String genre, int year) {
        this.id = nextId;
        nextId++;
        if (title == null || title.isBlank()) {
            this.title = "Untitled";
        } else {
            this.title = title;
        }
        this.author = author;
        this.genre = genre;
        setYear(year);
    }

    // Task 2a: a shorter way to create a book. The genre must become "Unknown" and the year 0.
    //          Replace the two wrong values. this(...) calls the constructor above.
    public Book(String title, String author) {
        this(title, author, "Unknown", 0);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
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

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setYear(int year) {
        if (year >= 1450 && year <= 2100) {
            this.year = year;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Book that))
        {
            return false;
        }
        return Objects.equals(title, that.getTitle()) && Objects.equals(author, that.getAuthor());
//        if (o == null || getClass() != o.getClass()) return false;
//        Book book = (Book) o;
//        return Objects.equals(title, book.title) && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author);
    }

    @Override
    public String toString() {
        return "#" + id + " " + title + " by " + author + " (" + year + "), " + genre;
    }
}
