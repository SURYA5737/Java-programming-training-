class studentid {
    String college = "NGP college";
    void displayCollege(){
        System.out.println(college);
    }
}
class student extends studentid{

}
class teacher extends studentid{

}
public class inheritence{
    public static void main(String[] args){
        student s = new student();
        teacher t = new teacher();
        s.displayCollege();
        t.displayCollege();
    }
}
