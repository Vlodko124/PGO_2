public class Reader {
    private String firstName;
    private String lastName;
    private int cardNumber;
    private int borrowedCount;

    public Reader(String firstName, String lastName, int cardNumber, int borrowedCount) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.cardNumber = cardNumber;
        this.borrowedCount = borrowedCount;
    }

    public void printData() {
        System.out.println("Reader: " + firstName + " " + lastName);
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Borrowed books: " + borrowedCount);
        System.out.println("----------------------");
    }

    public void increaseBorrowedCount() {
        borrowedCount++;
        System.out.println(firstName + " borrowed a book. Total: " + borrowedCount);
    }

    public void decreaseBorrowedCount() {
        if (borrowedCount > 0) {
            borrowedCount--;
            System.out.println(firstName + " returned a book. Total: " + borrowedCount);
        } else {
            System.out.println(firstName + " has no borrowed books.");
        }
    }
}