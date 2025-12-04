class Animal {
    public final void makeSound() {  // final-метод
        System.out.println("Animal makes a sound");
    }
}

final class Dog extends Animal {
    public void makeSound() { // Cannot override the final method from Animal
        System.out.println("Dog barks"); 
    }
}

// Практика 2
class Puppy extends Dog {} // The type Puppy cannot subclass the final class Dog

public class Main {
    public static void main(String[] args) {
        // Практика 1
        Dog dog = new Dog();
        dog.makeSound(); // Если убрать попытку переопределения финального метода, вызовется метод из суперкласса
    }
}