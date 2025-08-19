import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DatasetReader {

    public List<Book> readBooksFromCsv(String csvPath) throws IOException {
        File file = new File(csvPath);
        if (!file.exists()) {
            throw new IOException("CSV file not found at: " + csvPath);
        }

        List<Book> books = new ArrayList<Book>();
        BufferedReader reader = new BufferedReader(
            new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)
        );
        try {
            String header = reader.readLine();
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] tokens = parseCsvLine(line);
                if (tokens.length != 7) {
                    // Skip malformed rows
                    continue;
                }
                try {
                    String title = tokens[0];
                    String author = tokens[1];
                    double userRating = Double.parseDouble(tokens[2]);
                    int reviews = Integer.parseInt(tokens[3]);
                    int price = Integer.parseInt(tokens[4]);
                    int year = Integer.parseInt(tokens[5]);
                    String genre = tokens[6];
                    books.add(new Book(title, author, userRating, reviews, price, year, genre));
                } catch (NumberFormatException ex) {
                    // Skip rows with invalid numeric fields
                }
            }
        } finally {
            reader.close();
        }
        return books;
    }

    private String[] parseCsvLine(String line) {
        List<String> parts = new ArrayList<String>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                parts.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        parts.add(current.toString());
        String[] arr = new String[parts.size()];
        for (int i = 0; i < parts.size(); i++) {
            arr[i] = parts.get(i).trim();
            if (arr[i].startsWith("\"") && arr[i].endsWith("\"") && arr[i].length() >= 2) {
                arr[i] = arr[i].substring(1, arr[i].length() - 1);
            }
        }
        return arr;
    }

    public int countBooksByAuthor(List<Book> books, String authorName) {
        int count = 0;
        if (authorName == null) {
            return 0;
        }
        for (Book book : books) {
            if (authorName.equalsIgnoreCase(book.getAuthor())) {
                count++;
            }
        }
        return count;
    }

    public Set<String> getAllAuthors(List<Book> books) {
        Set<String> authors = new HashSet<String>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        return authors;
    }

    public List<String> getBookTitlesByAuthor(List<Book> books, String authorName) {
        List<String> titles = new ArrayList<String>();
        if (authorName == null) {
            return titles;
        }
        for (Book book : books) {
            if (authorName.equalsIgnoreCase(book.getAuthor())) {
                titles.add(book.getTitle());
            }
        }
        return titles;
    }

    public List<Book> getBooksByExactRating(List<Book> books, double rating) {
        List<Book> result = new ArrayList<Book>();
        for (Book book : books) {
            if (Double.compare(book.getUserRating(), rating) == 0) {
                result.add(book);
            }
        }
        return result;
    }

    public List<String> getTitlesAndPricesByAuthor(List<Book> books, String authorName) {
        List<String> pairs = new ArrayList<String>();
        if (authorName == null) {
            return pairs;
        }
        for (Book book : books) {
            if (authorName.equalsIgnoreCase(book.getAuthor())) {
                pairs.add(book.getTitle() + " | $" + book.getPrice());
            }
        }
        return pairs;
    }
}


