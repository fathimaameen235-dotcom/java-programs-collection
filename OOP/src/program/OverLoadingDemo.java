package program;

class Calculator {

    // add 2 numbers
    int add(int a, int b) {
        return a + b;
    }

    // add 3 numbers (overloaded method)
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // add double values
    double add(double a, double b) {
        return a + b;
    }
}

public class OverLoadingDemo {
    public static void main(String[] args) {

        Calculator obj = new Calculator();

        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));
        System.out.println(obj.add(10.5, 20.5));
    }
}