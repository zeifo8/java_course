/*
Принцип подстановки Лискова (LSP):
- Подкласс должен быть взаимозаменяем с базовым классом без изменения корректности программы.
- Нельзя усиливать предусловия, ослаблять постусловия или нарушать инварианты базового типа.
- Практически это значит: если код работает с объектом базового класса, он должен
  корректно работать и с любым его подклассом.
*/
class Animal{
    // Базовый класс: объявляет контракт (метод makeSound)
    public void makeSound(){
        System.out.println("Animal sound");
    }
}

// Подкласс Dog соблюдает контракт Animal - соответсвует LSP
class Dog extends Animal{
    @Override
    public void makeSound(){
        System.out.println("Woof");
    }
}

// Подкласс Cat также соблюдает контракт Animal - соответсвует LSP
class Cat extends Animal{
    @Override
    public void makeSound(){
        System.out.println("Meow");
    }
}

public class Main {
    public static void main(String[] args){
        Animal dog = new Dog();
        Animal cat = new Cat();

        playSound(dog);
        playSound(cat);
    }

    // Метод принимает базовый тип Animal
    // В соответствии с LSP мы можем передать сюда любой подкласс Animal
    // (Dog или Cat) и поведение останется корректным.
    static void playSound(Animal x) {
        x.makeSound();
    }
}
