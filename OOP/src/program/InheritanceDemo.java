package program;

class A {
    void showA() {
        System.out.println("Class A");
    }
}

class B extends A {
    void showB() {
        System.out.println("Class B");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        B obj = new B();
        obj.showA();
        obj.showB();
    }
}