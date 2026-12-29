import java.util.*;
public class linkedlist {
    public static void main(String[] args){
        LinkedList<String> movies = new LinkedList<>();
        movies.add("Thuppaki");
        movies.add("Master");
        movies.add("Leo");
        movies.add("kathi");
        movies.add("Mersal");

        System.out.println("The movies are:" + movies);
        movies.addFirst("Sarkar");
        movies.addLast("Jilla");
        System.out.println(movies.peek());
        System.out.println(movies.poll());
        movies.remove("Jilla");
        System.out.println(movies.contains("Leo"));
        System.out.println(movies.size());
        System.out.println(movies);
    }  
}
