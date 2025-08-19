import java.io.IOException;
import java.util.List;
import java.util.Set;

public class Driver {
    public static void main(String[] args) {
        String csvPath = "D:/SWECLASS/AmazonBooks/data.csv";
        if (args.length > 0) {
            csvPath = args[0];
        }

        DatasetReader reader = new DatasetReader();
        try {
            List<Book> books = reader.readBooksFromCsv(csvPath);
            System.out.println("Loaded books: " + books.size());

            // Demo: print first 5 books
            for (int i = 0; i < Math.min(5, books.size()); i++) {
                books.get(i).printDetails();
            }

            // Sample tasks demonstration
            String sampleAuthor = books.isEmpty() ? "" : books.get(0).getAuthor();
            int count = reader.countBooksByAuthor(books, sampleAuthor);
            System.out.println("\nTotal books by '" + sampleAuthor + "': " + count);

            Set<String> authors = reader.getAllAuthors(books);
            System.out.println("\nAll authors (first 10):");
            int shown = 0;
            for (String a : authors) {
                System.out.println("- " + a);
                shown++;
                if (shown >= 10) break;
            }

            List<String> titles = reader.getBookTitlesByAuthor(books, sampleAuthor);
            System.out.println("\nBooks by '" + sampleAuthor + "':");
            for (String t : titles) {
                System.out.println(t);
            }

            double sampleRating = 4.7;
            List<Book> byRating = reader.getBooksByExactRating(books, sampleRating);
            System.out.println("\nBooks with rating " + sampleRating + ": " + byRating.size());
            for (int i = 0; i < Math.min(5, byRating.size()); i++) {
                byRating.get(i).printDetails();
            }

            List<String> titlePrice = reader.getTitlesAndPricesByAuthor(books, sampleAuthor);
            System.out.println("\nTitle and price for '" + sampleAuthor + "':");
            for (String tp : titlePrice) {
                System.out.println(tp);
            }
        } catch (IOException e) {
            System.err.println("Failed to read CSV: " + e.getMessage());
        }
    }
}


