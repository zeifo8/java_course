class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // проверка на одинаковые ссылки
        if (obj == null) return false; // null не равен объекту
        if (getClass() != obj.getClass()) return false; // проверка совпадения классов

        Person other = (Person) obj; // безопасное приведение типа
        return age == other.age &&  // сравнение полей
               (name == null ? other.name == null : name.equals(other.name));
    }
    /*
    Соглашения метода equals
    Рефлексивность: x.equals(x) = true.
    Симметричность: x.equals(y) = y.equals(x).
    Транзитивность: если x.equals(y) = true и y.equals(z) = true => x.equals(z) = true.
    Согласованность: многократные вызовы x.equals(y) должны давать один и тот же результат, пока объекты не изменились.
    Сравнение с null: x.equals(null) всегда должно быть false.
    */
}

public class Main {
    public static void main(String[] args) {
        Person p1 = new Person("Alice", 25);
        Person p2 = new Person("Alice", 25);
        Person p3 = new Person("Bob", 30);

        System.out.println(p1.equals(p2)); // true
        System.out.println(p1.equals(p3)); // false
    }
}
