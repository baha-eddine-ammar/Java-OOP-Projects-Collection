import java.util.*;

public class Library {
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();

    public void addBook(Book b) { books.put(b.getIsbn(), b); }
    public void addMember(Member m) { members.put(m.id, m); }

    public void loan(String isbn, String memberId) throws Exception {
        Book b = books.get(isbn);
        Member m = members.get(memberId);
        if (b == null) throw new Exception("Book not found");
        if (m == null) throw new Exception("Member not found");
        if (!b.isAvailable()) throw new Exception("Book not available");
        m.borrow(b);
    }

    public void giveBack(String isbn, String memberId) throws Exception {
        Book b = books.get(isbn);
        Member m = members.get(memberId);
        if (b == null || m == null) throw new Exception("Invalid data");
        m.returned(b);
    }
}
