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
 * @date 11/11/2025
 */
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class library {
    private List<Book> books;

    public library(List<Book> books) {
        this.books = new ArrayList<>(books);
    }
    public library() {
        this.books = new ArrayList<>();
    }

    public static void loadbooks(String[] args) {
        
    }
public static void 







    public static void searchbook(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("what's the book name?");
        String nameinput = scanner.nextline();
        System.out.println("What's the author?");
        String authorinput = scanner.nextline();
        System.out.println("What's the genre?");
        String genreinput = scanner.nextline();
    }
    public static void main(String[] args) {
        System.out.println("sort your own damn books");
    }
}
