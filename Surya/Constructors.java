class Constructors {
    String name;
    int age;

    void display(){
        System.out.println(name);
        System.out.println(age);
    }
public static void main(String[] args){
    Constructors c1 = new Constructors();
    c1.display();
}
}
