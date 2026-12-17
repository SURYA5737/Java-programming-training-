public class problem11 {
    String name;
    int rollno;
    int mark;
    void displayName(){
        System.out.println("Student Name: " + name);
    }
    void displayrollno(){
        System.out.println("Roll no: " + rollno);
    }
    void displaymark(){
        System.out.println("Mark :" + mark);
    }
            public static void main(String[] args) {
                problem11 s1 = new problem11();
                s1.name = "bailapadi yaswand";
                s1.displayName();
                s1.rollno = 124;
                s1.displayrollno();
                s1.mark = 99;
                s1.displaymark();
        }
}