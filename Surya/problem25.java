class shape{
    double calculateArea(){
        System.out.println("Area of shape");
        return 0;
    }
}
class Circle extends shape {
    double radius;
    Circle(double r){
        radius = r;
    }
    @Override
    double calculateArea(){
        double area = 3.14*radius*radius;
        System.out.println("Area of Circle:" + area);
        return area;
    }
}
class Rectangle extends shape {
    double length,breadth;
    Rectangle(double l,double b){
        length = l;
        breadth = b;
    }
    @Override
    double calculateArea(){
        double area = length*breadth;
        System.out.println("Area of Rectangle:" + area);
        return area;
    }
}
class Triangle extends shape {
    double base,height;
    Triangle(double b,double h){
        height = h;
        base = b;
    }
    @Override
    double calculateArea(){
        double area = 0.5*base*height;
        System.out.println("Area of Triangle:" + area);
        return area;
    }
}
class problem25 {
    public static void main(String[] args) {
        shape s;
        s = new Circle(7);
        double circleArea = s.calculateArea();
        s = new Rectangle(7, 14);
        double rectangleArea = s.calculateArea();
        s = new Triangle(7, 14);
        double triangleArea = s.calculateArea();
        if(circleArea > rectangleArea && circleArea > triangleArea){
            System.out.println("Area of circle is largest:" + circleArea);
        }else if (rectangleArea > circleArea && rectangleArea > triangleArea){
            System.out.println("Area of Rectangle is largest" + rectangleArea);
        }else{
            System.out.println("Area of triangle is largest" + triangleArea);
        }
    }
}
