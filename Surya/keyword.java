class keyword {
    String name;
    int age;

    keyword(String name,int age){
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(name);
         System.out.println(age);
    }
    public static void main(String[] args){
        keyword s1 = new keyword("ABC",20);
        s1.display();
    }
    
}
