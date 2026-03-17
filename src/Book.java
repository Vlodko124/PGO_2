public class Book {
    private final String title;
    private final String author;
    private final int pageCount;
    private boolean available;
    public Book(String title, String author, int pageCount, boolean available) {
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
        this.available = available;
    }
    public void printInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pageCount);
        System.out.println("Available: " + (available ? "Yes" : "No"));
        System.out.println("----------------------");
    }
    public void borrow() {
        if (available) {
            available = false;
            System.out.println("You borrowed \"" + title + "\".");
        } else {
            System.out.println("Sorry, \"" + title + "\" is not available.");
        }
    }
    public void returnBook() {
        if (!available) {
            available = true;
            System.out.println("You returned \"" + title + "\".");
        } else {
            System.out.println("\"" + title + "\" was not borrowed.");
        }
    }
    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }
}