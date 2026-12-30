import java.util.*;
public class linkedhashset{
    public static void main(String[] args){
        LinkedHashSet<String> course = new LinkedHashSet<>();
        course.add("AI");
        course.add("Data Structure");
        course.add("Maths");
        course.add("English");
        System.out.println(course);
        System.out.println(course.contains("Maths   "));
        course.remove("English");
        System.out.println(course);
        System.out.println("The courses are:" + course.size());
    }
}