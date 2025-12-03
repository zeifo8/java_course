package pckg1;

/**
 * Класс в том же пакете pkg1: видит всё, кроме private членов ClassA.
 */
public class SamePackageClass {
    public void access() {
        ClassA a = new ClassA();
        System.out.println("Inside pkg1.SamePackageClass");

        // Private поля и методы недоступны
        System.out.println("defaultField = " + a.defaultField);
        System.out.println("protectedField = " + a.protectedField);
        System.out.println("publicField = " + a.publicField); 

        a.defaultMethod();
        a.protectedMethod();
        a.publicMethod();
    }
}

