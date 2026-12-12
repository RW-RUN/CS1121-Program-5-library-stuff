/**
 * The Main method for the Library class. Creates a user interface
 *
 * @author Ethan Bruner
 * @email eibruner@mtu.edu
 * 
 * @date 12/12/2026
 */

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    Library library = new Library();
    boolean running = true;

    while (running) {
            System.out.println();
            System.out.println("1. Load a file containing books");
            System.out.println("2. Show books");
            System.out.println("3. Remove a book");
            System.out.println("4. Search by id");
            System.out.println("5. Show keywords");
            System.out.println("6. Search by author");
            System.out.println("7. Search by keyword");
            System.out.println("8. Search by title");
            System.out.println("0. Quit");
            System.out.print("Please Enter Your Choice: ");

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