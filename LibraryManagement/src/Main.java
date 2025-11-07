public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Book b1 = new Book("978-1", "Clean Code");
        Book b2 = new Book("978-2", "Effective Java");
        lib.addBook(b1); lib.addBook(b2);

        Member m = new Member("M001", "Amina");
        lib.addMember(m);

        try {
            lib.loan("978-1", "M001");
            System.out.println(b1 + " loaned to " + m);
            lib.giveBack("978-1", "M001");
            System.out.println(b1 + " returned.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
