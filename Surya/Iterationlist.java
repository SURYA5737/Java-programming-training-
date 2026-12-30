import java.util.*;
public class Iterationlist {
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        students.add("Akil");
        students.add("balu");
        students.add("ramesh");
        students.add("hari");
        Iterator<String> itr = students.iterator();
        while(itr.hasNext()){
            String name = itr.next();
            if(name.equals("Akil")){
                itr.remove();
            }
        }
        System.out.println("Updated Students list:"  + students);
    } 
    
}
