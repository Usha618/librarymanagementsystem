package librarymanagementsystem;

import java.util.*;

public class Library {

    private List<Book> books = new ArrayList<>();
    private Map<Integer, Integer> issuedBooks = new HashMap<>(); // bookId -> userId

    public void addBook(Book book) {
        books.add(book);
    }

    public void displayBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void issueBook(int bookId, User user) {
        for (Book book : books) {
            if (book.getId() == bookId) {
                if (!book.isIssued()) {
                    book.issue();
                    issuedBooks.put(bookId, user.getUserId());
                    System.out.println("Book issued to " + user.getName());
                } else {
                    System.out.println("Book already issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(int bookId, User user) {
        for (Book book : books) {
            if (book.getId() == bookId) {
                if (book.isIssued() && issuedBooks.get(bookId) == user.getUserId()) {
                    book.returned();
                    issuedBooks.remove(bookId);
                    System.out.println("Book returned by " + user.getName());
                } else {
                    System.out.println("This book was not issued to you.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }
}
