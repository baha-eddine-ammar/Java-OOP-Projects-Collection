import java.util.*;

public class Member {
    private String id;
    private String name;
    private List<Book> borrowed = new ArrayList<>();

    public Member(String id, String name) {
        this.id = id; this.name = name;
    }

    public void borrow(Book book) {
        borrowed.add(book);
        book.setAvailable(false);
    }

    public void returned(Book book) {
        borrowed.remove(book);
        book.setAvailable(true);
    }

    public String toString() {
        return name + " [" + id + "]";
    }
}
