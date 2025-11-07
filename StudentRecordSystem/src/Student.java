import java.util.*;

public class Student {
    private String id;
    private String name;
    private Map<String, Double> grades = new HashMap<>();

    public Student(String id, String name) {
        this.id = id; this.name = name;
    }

    public void addGrade(String course, double grade) { grades.put(course, grade); }
    public double getGPA() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (double g : grades.values()) sum += g;
        return sum / grades.size();
    }

    @Override
    public String toString() {
        return name + " (" + id + ") GPA: " + String.format("%.2f", getGPA());
    }
}
