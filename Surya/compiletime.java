 class compiletime  {
    static int add(int a,int b){
        return a+b;
    }
    static int add(int a,int b,int c){
        return a+b+c;

    }
    static double add(double c,double d){
        return c+d;
    }
    static double add(double f,int g){
        return f+g;
    }
        public static void main(String[] args){
           System.out.println(add(5,5));
           System.out.println(add(4,5,7));
           System.out.println(add(4.5,5.7));
           System.out.println(add(5.5,5));
        }
    }