class Calculator {
    int total(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    double avg(int a, int b, int c, int d) {
        return (a + b + c + d) / 4.0;
    }
}

public class compiletime2 {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println(c.total(10, 40, 50, 80));
        System.out.println(c.avg(10, 40, 50, 80));
    }
}