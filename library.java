/*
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
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Set;

public class library {
    private List<Book> books;
//--------------------constructors---------------------------
    public library(List<Book> books) {
        this.books = new ArrayList<>(books);
    }
    public library() {
        this.books = new ArrayList<>();
    }   
//--------------------methods---------------------------
    public static void LoadBooks(String filename) throws FileNotFoundException {
        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNextLine()) {
                String[] fields = scanner.nextLine().split(",", -1);

                if (fields.length != 4) {
                    throw new IllegalArgumentException("Expected 4 fields per book, got " + fields.length);
                }

                List<String> keywords = new ArrayList<>();
                if (!fields[3].isEmpty()) {
                    for (String keyword : fields[3].split(";")) {
                        keywords.add(keyword.trim());
                    }
                }
                Book newBook = new Book(fields[0].trim(), fields[1].trim(), Integer.parseInt(fields[2].trim()), keywords);
            }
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
    public static void getAllBooksByAuthor(String author) {

    }
    public static void getAllBooksWithKeyword(String keyword) {

    }
    public static void getAllBooksWithTitleLike(String title) {

    }

 
  

    //--------------------main method---------------------------
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        library library = new library();
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("1. Load books from file");
            System.out.println("2. Show books");
            System.out.println("3. Remove book");
            System.out.println("4. Show keywords");
            System.out.println("5. Search by id");
            System.out.println("6. Search by author");
            System.out.println("7. Search by keyword");
            System.out.println("8. Search by title");
            System.out.println("0. Quit");
            System.out.print("Choice: ");

            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("File name: ");
                    library.LoadBooks(input.nextLine().trim());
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
