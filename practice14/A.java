// Инициализация в конструкторе
public class A {
    public final int a;

    public A(int value) {
        this.a = value;
    }
}

// Инициализация при объявлениии
public class A {
    public final int a = 5;
}

// Инициализация в блоке инициализации
public class A{
    public final int a;

    {
        a = 5;
    }
}