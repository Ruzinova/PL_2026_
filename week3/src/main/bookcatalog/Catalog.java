package bookcatalog;

// Task 5. The first runnable program of the classes.Book Review Platform.
// Optional program argument: a genre, for example  Classic
//
// Expected output when started with the argument Classic:
//   Books on the shelf: 4
//   #1 Dune by Frank Herbert (1965), Science fiction
//   #2 Emma by Jane Austen (1815), Classic
//   #3 neuromancer by William Gibson (1984), Science fiction
//   #4 Jane Eyre by Charlotte Brontë (1847), Classic
//   Oldest: #2 Emma by Jane Austen (1815), Classic
//   Classic: 2
public class Catalog {
    public static void main(String[] args) {
        Book[] shelf = new Book[6];
        System.out.println("test");
        shelf[0] = new Book("Title 1", "Author 1", "Science Fiction", 1890);
        shelf[1] = new Book("Title 2", "Author 2", "Drama",           2026);
        shelf[2] = new Book("Title 3", "Author 3", "Action",          1732);
        shelf[3] = new Book("Title 4", "Author 4", "Romance",         1400);
        shelf[4] = new Book("Title 5", "Author 5", "Thriller",        1956);
        shelf[5] = new Book("Title 6", "Author 6", "Fantasy",         2150);

        for (Book book : shelf)
        {
            System.out.println(book);
        }

        System.out.println("Current num of books: " + CatalogTools.countBooks(shelf));
        System.out.println("Oldest:" + CatalogTools.oldest(shelf));
        if (args.length > 0)
        {
            String catalog = args[0];
            System.out.println("Number of book from genre " + catalog + ": " + CatalogTools.countByGenre(shelf, catalog));
        }
    }
}
