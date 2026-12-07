public class Calculator{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
    double add(double a,double b){
        return a+b;
    }
    double add(int a,double b){
        return a+b;
    }
    int multiply(int a,int b){
        return a*b;
    }
    int multiply(int a,int b,int c){
        return a*b*c;
    }
    double multiply(double a,double b){
        return a*b;
    }
    public static void main(String[] args){
        Calculator c1=new Calculator();
        System.out.println("Addition of two integers: "+c1.add(10,20));
        System.out.println("Addition of three integers: "+c1.add(10,20,30));
        System.out.println("Addition of two doubles: "+c1.add(10.5,20.5));
        System.out.println("Addition of different data types: "+c1.add(10,20.5));
        System.out.println("Multiplication of two integers: "+c1.multiply(5,4));
        System.out.println("Multiplication of three integers: "+c1.multiply(2,3,4));
        System.out.println("Multiplication of two doubles: "+c1.multiply(2.5,4.5));
    }
}