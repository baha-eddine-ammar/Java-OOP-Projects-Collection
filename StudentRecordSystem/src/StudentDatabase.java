import java.util.*;

public class StudentDatabase {
    private Map<String, Student> students = new HashMap<>();

    public void addStudent(Student s) { students.put(s.toString(), s); }
    public void register(Student s) { students.put(s.toString(), s); }

    public Student findById(String id) {
        for (Student s : students.values()) {
            if (s.toString().contains(id)) return s;
        }
        return null;
    }
}
