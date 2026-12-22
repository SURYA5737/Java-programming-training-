class STUDENT{
    String name = "yeswinth";
    int age = 69;
    double salary = 69696;
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(salary);
    }
}
class STUDENT2 extends STUDENT{

}
class STUDENT3 extends STUDENT2{

}
public class multilevelinheritence{
    public static void main(String[] args) {
        STUDENT2 s1 = new STUDENT2();
        STUDENT3 s2 = new STUDENT3();
        s1.display();
        s2.display();
    }
}
