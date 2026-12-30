import java.util.*;
public class hash1 {
    public static void main(String[] args){
        HashSet<String> course = new HashSet<>();
        course.add("java");
        course.add("python");
        course.add("R program");
        course.add("C program");
        System.out.println(course);
        System.out.println(course.contains("python"));
        course.remove("C program");
        System.out.println(course);
        System.out.println("The courses are:" + course.size());

    }
}
