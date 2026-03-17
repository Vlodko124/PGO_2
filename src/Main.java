public class Main {
    public static void main(String[] args) {
        Library library = new Library(5);
        Book b1 = new Book("Book 1", "Author 1", 328, true);
        Book b2 = new Book("Book 2", "Author 2", 310, true);
        Book b3 = new Book("Book 3", "Author 3", 464, false);
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.printAvailableBooks();
        b1.borrow();
        b1.borrow();
        b1.returnBook();
        Book found = library.findBookByTitle("Book 1");
        if (found != null) {
            System.out.println("Found book:");
            found.printInfo();
        } else {
            System.out.println("Book not found.");
        }
        int availableCount = library.countAvailableBooks();
        System.out.println("Number of available books: " + availableCount);
    }
}