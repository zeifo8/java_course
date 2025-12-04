// Интерфейс с default и static методами
interface MyInterface {
    // неабстрактный default-метод (с реализацией)
    default void sayHello() {
        System.out.println("Hello from MyInterface.default");
    }

    // статический метод интерфейса
    static void util() {
        System.out.println("Utility from MyInterface.static");
    }
}

// Класс, реализующий интерфейс (может переопределить default-метод или оставить как есть)
class Impl implements MyInterface {
    @Override
    public void sayHello() {
        System.out.println("Hello from Impl.sayHello");
    }

    public void callDefaultOfInterface() {
       MyInterface.super.sayHello(); // Нужно указать имя интерфейса перед super
    }
}

// Практика 2
interface A {
    default void greet() {
        System.out.println("A.greet");
    }
}
interface B {
    default void greet() {
        System.out.println("B.greet");
    }
}

class C implements A, B {
    // Компилятор требует явного разрешения неопределённости:
    @Override
    public void greet() {
        // можно выбрать, чью реализацию использовать, или написать свою:
        // Вызов реализации из A:
        A.super.greet(); // вызов A.greet()
        // Вызов реализации из B:
        B.super.greet(); // вызов B.greet()
        // Или свой код:
        System.out.println("C.greet custom");
    }
}

public class Main {
    public static void main(String[] args) {
        // Практика 1
        Impl impl = new Impl();

        // Вызов default-метода через экземпляр класса (вызовется переопределение, если оно есть)
        impl.sayHello();

        // Если класс НЕ переопределял default, то impl.sayHello() вызвало бы реализацию MyInterface.sayHello()

        // Вызов default-метода через отдельный метод в классе
        impl.callDefaultOfInterface();

        // Вызов статического метода интерфейса — только через имя интерфейса
        MyInterface.util();
    }
}