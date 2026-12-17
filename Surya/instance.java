public class instance{
    String name;
    //static method 
    static void displayPlace(){
        System.out.println("Coimbatore");
    }
    //instance method
    void name(){
        System.out.println("Student name:" + name);
    }
        public static void main(String[] args){
            instance.displayPlace();
            instance s1 = new instance();
            s1.name = "ABC";
            s1.name();
            

        }
    }




    

