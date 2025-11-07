public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("S001", "Sami");
        s1.addGrade("Math", 15);
        s1.addGrade("CS", 18);

        Student s2 = new Student("S002", "Laila");
        s2.addGrade("Math", 12);
        s2.addGrade("CS", 14);

        System.out.println(s1);
        System.out.println(s2);
    }
}
