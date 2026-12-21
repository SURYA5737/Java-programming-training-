class constructoroverload {
    String name;
    int age;
    String department;

    constructoroverload() {
        name = "FGH";
        age = 29;
        department = "MECH";
    }

    constructoroverload(String n) {
        name = n;
        age = 20;
        department = "CS";
    }

    constructoroverload(String n, int a) {
        name = n;
        age = a;
        department = "CSE";
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(department);
    }

    public static void main(String[] args) {
        constructoroverload c1 = new constructoroverload();
        constructoroverload c2 = new constructoroverload("ABC");
        constructoroverload c3 = new constructoroverload("Yaswinth", 69);

        c1.display();
        c2.display();
        c3.display();
    }
}