package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

class Student {
    private String id;
    private String fullName;
    private double gpa;

    public Student(String id, String fullName, double gpa) {
        this.id = id;
        this.fullName = fullName;
        this.gpa = gpa;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return id + " (" + fullName + ", gpa=" + gpa + ")";
    }
}

public class Task19StudentRegistry {
    public static void main(String[] args) {
        HashMap<String, Student> registry = new HashMap<>();

        Student s1 = new Student("ST-101", "Іван Петренко", 82.0);
        Student s2 = new Student("ST-102", "Марія Коваль", 55.0);
        Student s3 = new Student("ST-103", "Андрій Савченко", 91.5);
        Student s4 = new Student("ST-104", "Дар'я Лисенко", 49.0);

        registry.put(s1.getId(), s1);
        registry.put(s2.getId(), s2);
        registry.put(s3.getId(), s3);
        registry.put(s4.getId(), s4);

        Student found = registry.get("ST-102");
        if (found != null) {
            found.setGpa(64.0);
        }

        var it = registry.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Student> entry = it.next();
            if (entry.getValue().getGpa() < 60.0) {
                it.remove();
            }
        }

        System.out.println("Реєстр студентів після фільтрації: " + registry);
    }
}
