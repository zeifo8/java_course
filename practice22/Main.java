class A {
    A(){
        System.out.println("Constructor of A");
    }
    int a = 5;

    void show() {
        System.out.println("Method of A, a = " + a);
    }
}

class B extends A {
    int a = 10;

    B() {
        super(); // вызов конструктора суперкласса A
        System.out.println("Constructor of B");
    }

    void show() {
        System.out.println("Method of B, a = " + a);
        System.out.println("Access super.a = " + super.a); // доступ к полю суперкласса A
        super.show(); // вызов метода суперкласса A
    }
}

// Практика 3
class A {
    int a;
    int b;
    int c;
    int z;

    public A() {
        z = 1;
    }

    public A(int a) {
        this(); // вызов конструктора без аргументов
        this.a = a;
    }

    public A(int a, int b) {
        this(a); // вызов конструктора с одним аргументом
        this.b = b;
    }

    public A(int a, int b, int c) {
        this(a, b); // вызов конструктора с двумя аргументами
        this.c = c;
    }
}

public class Main {
    public static void main(String[] args) {
        // Практика 1
        B b = new B();
        b.show();

        // Практика 2
        /*
        super.a и super.method() будут обращаться к классу полю a и методу method() класса A
         */
    }
}
