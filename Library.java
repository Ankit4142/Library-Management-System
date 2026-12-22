import java.util.LinkedHashMap;
import java.util.Map;

public class Library {
    private final Map<String, Book> books = new LinkedHashMap<>();
    private final Map<String, LibraryMember> members = new LinkedHashMap<>();

    public void addBook(Book book) throws LibraryException {
        if (books.containsKey(book.getId())) {
            throw new LibraryException("A book with this ID already exists.");
        }
        books.put(book.getId(), book);
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books are currently available in the library.");
            return;
        }

        System.out.println("\n--- BOOK LIST ---");
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }

    public void registerMember(LibraryMember member) throws LibraryException {
        if (members.containsKey(member.getMemberId())) {
            throw new LibraryException("A member with this ID is already registered.");
        }
        members.put(member.getMemberId(), member);
    }

    public void issueBook(String bookId, String memberId) throws LibraryException {
        Book book = books.get(bookId);
        if (book == null) {
            throw new LibraryException("Book ID not found.");
        }
        if (!members.containsKey(memberId)) {
            throw new LibraryException("Member ID not found. Register the member first.");
        }
        if (book.isIssued()) {
            throw new LibraryException("This book is already issued.");
        }

        book.markIssued();
        System.out.println("Book issued successfully to " + members.get(memberId).getName() + ".");
    }

    public void returnBook(String bookId) throws LibraryException {
        Book book = books.get(bookId);
        if (book == null) {
            throw new LibraryException("Book ID not found.");
        }
        if (!book.isIssued()) {
            throw new LibraryException("This book has not been issued.");
        }

        book.markReturned();
        System.out.println("Book returned successfully!");
    }
}
