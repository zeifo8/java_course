import pckg1.*;
import pckg2.*;

public class Main {
    public static void main(String[] args) {
        // Демонстрация доступа внутри самого класса
        ClassA a = new ClassA();
        a.printFromClassA();

        // Класс в том же пакете pkg1 (через импорт) демонстрирует package-private доступ
        new SamePackageClass().access();

        // Подкласс в другом пакете — демонстрирует protected (наследование)
        new SubClassA().access();

        // Класс в другом пакете, не-наследник — видит только public
        new OtherClassOtherPackage().access();
    }
}
