import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getName());
    }

    public void issueBook(String title, String userId) {
        Book book = findBook(title);
        if (book != null && !book.isIssued()) {
            book.issueBook();
            System.out.println("Book issued to User ID: " + userId);
        } else {
            System.out.println("Book not available or already issued.");
        }
    }

    public void returnBook(String title) {
        Book book = findBook(title);
        if (book != null && book.isIssued()) {
            book.returnBook();
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book not found or was not issued.");
        }
    }

    public void showBooks() {
        System.out.println("\n--- Books in Library ---");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private Book findBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }
}
