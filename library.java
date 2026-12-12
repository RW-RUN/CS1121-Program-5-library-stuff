/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Ryan Wentzler
 * @email rtwentzl@mtu.edu
 * 
 * @author Ethan Bruner
 * @email eibruner@mtu.edu
 *
 * @author Felix Wirtala
 * @email fswirtal
 *
 * @date 12/12/2026
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class LibraryAI {
    private List<Book> books;

    public LibraryAI(List<Book> books) {
        this.books = new ArrayList<>(books);
    }

    public LibraryAI() {
        this.books = new ArrayList<>();
    }

    public void loadBooks(String fileName) {
        try (Scanner file = new Scanner(new File(fileName), "UTF-8")) {
            int count = Integer.parseInt(file.nextLine().trim());

            for (int i = 0; i < count; i++) {
                int id = Integer.parseInt(file.nextLine().trim());
                String title = file.nextLine().trim();
                String author = file.nextLine().trim();

                List<String> keywords = new ArrayList<>();
                for (String keyword : file.nextLine().split(",")) {
                    keywords.add(keyword.trim());
                }

                books.add(new Book(title, author, id, keywords));
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not find the file: " + fileName);
        }
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public List<String> getAllKeywords() {
        List<String> all = new ArrayList<>();
        for (Book book : books) {
            all.addAll(book.getKeywords());
        }
        return new ArrayList<>(Set.copyOf(all));
    }

    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> matches = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                matches.add(book);
            }
        }
        return matches;
    }

    public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> matches = new ArrayList<>();
        for (Book book : books) {
            for (String k : book.getKeywords()) {
                if (k.equalsIgnoreCase(keyword)) {
                    matches.add(book);
                    break;
                }
            }
        }
        return matches;
    }

    public List<Book> getAllBooksWithTitleLike(String search) {
        List<Book> matches = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(search.toLowerCase())) {
                matches.add(book);
            }
        }
        return matches;
    }

    private static void printBooks(List<Book> results) {
        if (results.isEmpty()) {
            System.out.println("No books found.");
        }
        for (Book book : results) {
            System.out.println(book);
        }
    }

    private static Book askForBook(Scanner input, LibraryAI library) {
        System.out.print("Book id: ");
        try {
            int id = Integer.parseInt(input.nextLine().trim());
            Book book = library.getBookById(id);
            if (book == null) {
                System.out.println("No book has that id.");
            }
            return book;
        } catch (NumberFormatException e) {
            System.out.println("The id must be a whole number.");
            return null;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LibraryAI library = new LibraryAI();
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("1. Load books from a file");
            System.out.println("2. Show all books");
            System.out.println("3. Remove a book");
            System.out.println("4. Show all keywords");
            System.out.println("5. Find a book by id");
            System.out.println("6. Search by author");
            System.out.println("7. Search by keyword");
            System.out.println("8. Search by title");
            System.out.println("0. Quit");
            System.out.print("Choice: ");

            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("File name: ");
                    library.loadBooks(input.nextLine().trim());
                    System.out.println("Books in library: " + library.getAllBooks().size());
                    break;
                case "2":
                    printBooks(library.getAllBooks());
                    break;
                case "3":
                    Book toRemove = askForBook(input, library);
                    if (toRemove != null) {
                        library.removeBook(toRemove);
                        System.out.println("Removed " + toRemove.getTitle());
                    }
                    break;
                case "4":
                        for (String keyword : library.getAllKeywords()) {
                        System.out.println(keyword);
                    }
                    break;
                   
                case "5":
                     Book found = askForBook(input, library);
                    if (found != null) {
                        System.out.println(found);
                    }
                    break;
                case "6":
                    System.out.print("Author's full name: ");
                    printBooks(library.getAllBooksByAuthor(input.nextLine().trim()));
                    break;
                case "7":
                    System.out.print("Keyword: ");
                    printBooks(library.getAllBooksWithKeyword(input.nextLine().trim()));
                    break;
                case "8":
                    System.out.print("Title contains: ");
                    printBooks(library.getAllBooksWithTitleLike(input.nextLine().trim()));
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Please enter a number from 0 to 8.");
            }
        }
    }
}





