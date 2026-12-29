import java.util.*;
public class collection3 {
    public static void main(String[] args){
        List<String> things = new ArrayList<>();
        things.add("bread");
        things.add("biscuits");
        things.add("vegetables");
        things.add("chips");
        things.add("eggs");
        things.add("milk");

        System.out.println("the shopping items are:" + things);
        things.set(1, "noodles");
        System.out.println(things.contains("eggs"));
        things.remove(3);
        System.out.println("The final shopping items are: "  + things);

    }
}
