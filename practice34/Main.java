// Практика 1
/*
Throwable - базовый класс всех ошибок и исключений, 
от него наследуются Error и Exception и в целом всё, что можно "бросить".
Error - используется для критических ошибок JVM, 
которые невозможно (и не нужно) обрабатывать в программе. (Например переполнение стека)
Exception - используется для исключительных ситуаций в программе, которые можно обработать.
RuntimeException - подкласс Exception - исключения времени выполнения, возникающие из-за ошибок в логике программы (деления на ноль)
*/

public class Main {
    static void setAge(int age) {
    if (age < 0) {
        throw new IllegalArgumentException("Возраст не может быть отрицательным");
    }
}

    public static void main(String[] args) {
        // Практика 2
        try {
            int x = 1 / 0; // генерируется ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль!");
        }

        try {
            int[] arr = {1};
            int x = arr[1]; // ошибки: индекс 5 вне диапазона
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: выход за пределы массива!");
        }

        try {
            setAge(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            Object obj = "ABC";
            Integer n = (Integer) obj; // невозможно преобразовать String - Integer
        } catch (ClassCastException e) {
            System.out.println("Ошибка: неверное приведение типа!");
        }

        try {
            String s = null;
            int len = s.length(); // здесь NPE
        } catch (NullPointerException e) {
            System.out.println("Ошибка: объект равен null!");
        }
    }
}