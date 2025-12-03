package pckg2;

import pckg1.ClassA;

/**
 * Подкласс ClassA в другом пакете — показывает доступ к protected (через наследование).
 */
public class SubClassA extends ClassA {
    public void access() {
        System.out.println("Inside pkg2.SubClass (subclass in other package)");

        // Private и package-private поля и методы недоступны

        System.out.println("protectedField (inherited) = " + protectedField);
        System.out.println("publicField = " + publicField);

        // Методы
        protectedMethod(); // доступен — наследуемый protected метод
        publicMethod();

        // если бы мы пытались обратиться к protectedField через экземпляр базового класса,
        // а не через наследуемое поле, была бы ошибка, тк в другом пакете это запрещено:
        // ClassA a = new ClassA();
        // System.out.println(a.protectedField);
    }
}
