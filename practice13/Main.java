
public class Main {
    public static void main(String[] args) {

        // Рекомендуемый способ - "static way"
        A.printVars();

        // Через объект класса
        A obj = new A();
        obj.printVars();

        // Через временный объект класса
        new A().printVars();

        // Внутри того же класса A — просто по имени метода
        // printVars();
        
    }
}
