// Практика 2
class Animal {
    void makeSound() {
        System.out.println("Animal make sound");
    }
}

class Dog extends Animal {
    void makeSound() {  // Переопределение метода
        System.out.println("Dog woofs");
    }
}

class Cat extends Animal{
    // Практика 2
    int makeSound(){ // Ошибка компиляции The return type is incompatible with Animal.makeSound()
        System.out.println("Cat meows");
    }

    // Практика 3
    @Override
    void makesound(){ // Сделали опечатку в названии и не заметили. Если написать @Override будет ошибка The method makesound() of type Cat must override or implement a supertype method
        System.out.println("Cat meows");
    }
}

public class Main {
    // Практика 1
    public static double square(double x){ // Перегрузка для double
        System.out.println("square(double x)");
        return x * x;
    }

    public static int square(int x){ // Перегрузка для int
        System.out.println("square(int x)");
        return x * x;
    }

    public static void main(String[] args) {
        // Практика 1
        System.out.println(square(5));
        System.out.println(square(5.5));
    }
}
