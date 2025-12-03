// Базовый класс
class Animal {
    // Переопределяемый метод
    public void speak() {
        System.out.println("Animal make sound");
    }


    // Перегружаемый метод
    public void info() {
        System.out.println("Animal info: no params");
    }

    // Перегрузки методов

    public void info(String name) {
        System.out.println("Animal info: name = " + name);
    }

    public void info(String name, int age) {
        System.out.println("Animal info: name = " + name + ", age = " + age);
    }
}

// Подкласс
class Dog extends Animal {
    // Переопределение
    @Override
    public void speak() {
        System.out.println("Dog woofs");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal a = new Animal();
        Dog d = new Dog();

        System.out.println("Перегрузка методов Animal.info");
        a.info();
        a.info("Barsik");
        a.info("Sharik", 5);

        System.out.println("Переопределение метода speak");
        a.speak();  // вызов метода базового класса
        d.speak();  // вызов переопределённого метода подкласса
    }
}
