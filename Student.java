// Student.java
// Represents a student with a roll number, name, and address.
//
// IMPROVED VERSION (Module 7 rewrite):
//   - Fields are now private final (proper encapsulation + immutability).
//   - The two separate Comparator classes from Module 6
//     (NameComparator.java and RollnoComparator.java) have been replaced
//     by two public static Comparator constants declared here.
//     These use Comparator.comparing(...) factory methods, removing two
//     entire source files from the project.

import java.util.Comparator;

public class Student {

    private final int rollno;
    private final String name;
    private final String address;

    // Replaces NameComparator.java -- case-insensitive alphabetical order by name.
    public static final Comparator<Student> BY_NAME =
            Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER);

    // Replaces RollnoComparator.java -- ascending order by roll number.
    public static final Comparator<Student> BY_ROLLNO =
            Comparator.comparingInt(Student::getRollno);

    // Constructor
    public Student(int rollno, String name, String address) {
        this.rollno  = rollno;
        this.name    = name;
        this.address = address;
    }

    // Getters
    public int getRollno()     { return rollno;  }
    public String getName()    { return name;    }
    public String getAddress() { return address; }

    // Produces a readable one-line description of the student
    @Override
    public String toString() {
        return String.format("Roll# %-4d | %-18s | %s", rollno, name, address);
    }
}
