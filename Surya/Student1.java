
import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int compareTo(Student s) {
        return this.marks - s.marks;
    }
}

public class Student1 {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(101, "Abc", 85));
        students.add(new Student(102, "Efg", 95));
        students.add(new Student(103, "Hij", 97));
        students.add(new Student(104, "Klm", 88));

        Collections.sort(students);

        System.out.println("Student sorted by marks");

        for (Student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}
