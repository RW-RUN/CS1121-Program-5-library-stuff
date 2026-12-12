 /**
 * The remove book, find by ID, and display keywords methods for the Library class.
 *
 * @author Ethan Bruner
 * @email eibruner@mtu.edu
 * 
 * @date 12/12/2026
 */
 
 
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