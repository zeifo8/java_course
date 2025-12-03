package pckg2;

import pckg1.ClassA;

/**
 * Класс в другом пакете, не являющийся подклассом — видит только public члены ClassA.
 */
public class OtherClassOtherPackage {
    public void access() {
        ClassA a = new ClassA();
        System.out.println("Inside pkg2.OtherClass (non-subclass in other package)");

        // private, package-private, protected поля и методы — недоступны

        // public доступно
        System.out.println("publicField = " + a.publicField);

        // только public методы доступны напрямую
        a.publicMethod();
    }
}
