import java.util.*;
public class iterationlist2 { 
    public static void main(String[] args){
        ArrayList<String> subjects = new ArrayList<>();
        subjects.add("english");
        subjects.add("DSA");
        subjects.add("java");
        subjects.add("python programming");
        subjects.add("R programming");
        ListIterator<String> itr = subjects.listIterator();
        System.out.println("forward direction");
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        System.out.println();
        System.out.println("backward direction:");
        while(itr.hasPrevious()){
            System.out.println(itr.previous());
        }
    }
}
