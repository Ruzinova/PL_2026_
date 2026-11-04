package bookcatalog;

// Helper methods that work on a shelf: an array of books in which some places may be empty (null).
// Task 4: make CatalogToolsTest green.
public class CatalogTools {

    // How many places of the shelf hold a book.
    public static int countBooks(Book[] shelf) {
        int count = 0;
        for (Book book : shelf)
        {
            if (book != null)
            {
                count++;
            }
        }
        return count;
    }

    // The book with the smallest year. null when the shelf holds no book.
    public static Book oldest(Book[] shelf) {

        Book oldest = null;
        for (Book book : shelf)
        {
            if (book != null && (oldest == null || book.isOlderThan(oldest)))
            {
                oldest = book;
            }
        }
        return oldest;
    }

    // How many books have this genre. Upper and lower case do not matter.
    public static int countByGenre(Book[] shelf, String genre) {
        int count = 0;

        for (Book book : shelf)
        {
            if (book != null && book.getGenre().equalsIgnoreCase(genre))
            {
                count++;
            }
        }
        return count;
    }

    // Stretch: a NEW array that holds all books of the shelf, without empty places,
    // sorted by year, oldest first. The shelf itself stays unchanged.
    public static Book[] sortedByYear(Book[] shelf) {
        int notNullCount = 0;
        for (Book book : shelf)
        {
            if (book != null)
            {
                ++notNullCount;
            }
        }
        Book[] sortedShelf = new Book[notNullCount];

        int sortedIndex = 0;
        for (Book book : shelf)
        {
            if (book != null)
            {
                sortedShelf[sortedIndex++] = book;
            }
        }

        Book temp;
        for (int i = 0; i < sortedShelf.length; i++)
        {
            for(int j = 0; j < sortedShelf.length - 1 - i; j++)
            {
                if (sortedShelf[j].getYear() > sortedShelf[j + 1].getYear())
                {
                    temp = sortedShelf[j];
                    sortedShelf[j] = sortedShelf[j + 1];
                    sortedShelf[j + 1] = temp;
                }
            }
        }
        return sortedShelf;
    }
}
