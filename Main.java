// Main.java
// Demonstrates storing 10 Student objects in an ArrayList and sorting
// them two different ways using the new generic SelectionSort.sort()
// method together with the Comparator constants declared on Student.
//
// IMPROVED VERSION (Module 7 rewrite):
//   Module 6 called two separate sort methods:
//       SelectionSort.sortByName(students);
//       SelectionSort.sortByRollno(students);
//   Module 7 calls the SAME generic method with different Comparators:
//       SelectionSort.sort(students, Student.BY_NAME);
//       SelectionSort.sort(students, Student.BY_ROLLNO);
//   This makes adding a new sort order (e.g., by address) a one-line
//   change instead of writing a whole new sort method.

import java.util.ArrayList;
import java.util.List;

public class Main {

    // Prints a labeled, framed list of students.
    private static void printList(String header, List<Student> students) {
        System.out.println("\n" + header);
        System.out.println("-".repeat(55));
        students.forEach(System.out::println);
        System.out.println("-".repeat(55));
    }

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(4,  "Diana Prince",   "Themyscira, Greece"));
        students.add(new Student(7,  "Bruce Wayne",    "Gotham City, NJ"));
        students.add(new Student(2,  "Lena Luthor",    "Metropolis, NY"));
        students.add(new Student(9,  "Arthur Curry",   "Atlantis, Pacific"));
        students.add(new Student(1,  "Zatanna Zatara", "New York, NY"));
        students.add(new Student(6,  "Clark Kent",     "Smallville, KS"));
        students.add(new Student(3,  "Hal Jordan",     "Coast City, CA"));
        students.add(new Student(10, "Barry Allen",    "Central City, MO"));
        students.add(new Student(5,  "Oliver Queen",   "Star City, CA"));
        students.add(new Student(8,  "Victor Stone",   "Detroit, MI"));

        printList("UNSORTED (insertion order):", students);

        SelectionSort.sort(students, Student.BY_NAME);
        printList("SORTED BY NAME (A to Z):", students);

        SelectionSort.sort(students, Student.BY_ROLLNO);
        printList("SORTED BY ROLL NUMBER (low to high):", students);
    }
}
