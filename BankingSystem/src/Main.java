public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("Example Bank");
        SavingsAccount s = new SavingsAccount("S001", 1000.0, 0.01);
        CheckingAccount c = new CheckingAccount("C001", 200.0, 500.0);
        bank.addAccount(s);
        bank.addAccount(c);

        System.out.println("Before transfer:");
        System.out.println(s);
        System.out.println(c);

        bank.transfer("S001", "C001", 300.0);

        System.out.println("After transfer:");
        System.out.println(s);
        System.out.println(c);

        s.applyInterest();
        System.out.println("After interest on savings:");
        System.out.println(s);
    }
}
