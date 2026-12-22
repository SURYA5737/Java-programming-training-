class Tree {
    void strong(){
        System.out.println("tree is very strong");
    }
}
class mango extends Tree{
    void yellow(){
         System.out.println("mango tree is tall and strong");
    }
}
class apple extends Tree{
    void red(){
       System.out.println("apple tree is short and weak"); 
    }
}
public class hierarchical{
    public static void main(String[] args){
        mango m = new mango();
        apple a = new apple();
        m.strong();
        m.yellow();

        a.strong();
        a.red();


    }
}
