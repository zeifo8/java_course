// Практика 1

import java.util.ArrayList;
import java.util.List;

class TypesExamples{
    static void examples() {
        // Дефолтные нулевые значения :
        byte defaultByte; // = 0
        short defaultShort; // = 0
        int defaultInt; // = 0
        long defaultLong; // = 0L
        float defaultFloat; // = 0.0f
        double defaultDouble; // = 0.0d
        char defaultChar; // = '\u0000'
        boolean defaultBoolean; // = false

        // целочисленные
        byte b1 = 42; // диапазон [-128, 127]
        short s1 = -1234; // диапазон [-32768, 32767]
        int i1 = 2025; // [-2^31, 2^31-1]
        long l1 = 1_000_000_000L; // [-2^63, 2^63-1]

        // с плавающей точкой
        float f1 = 3.14f; // приблизительная точность ~7 значащих цифр
        double d1 = 2.6547845255418; // приблизительная точность ~15-16 значащих цифр

        // символ
        char ch1 = 'A'; // диапазон [0, 65535]

        // boolean
        boolean flagTrue = true; // значения {false, true}

        System.out.println("byte - " + b1);
        System.out.println("short - " + s1);
        System.out.println("int - " + i1);
        System.out.println("long - " + l1);
        System.out.println("float - " + f1);
        System.out.println("double - " + d1);
        // Для char показываем как код и как символ 
        System.out.println("char - code(" + (int)ch1 + ") value('" + ch1 + "')");
        System.out.println("boolean - " + b1);
    }
}


class MixedArithmetic {
    public static void examples() {
        // Практика 5 
        byte b1 = 10;
        short s1 = 20;
        int i1 = 100;
        long l1 = 1000L;
        float f1 = 1.5f;
        double d1 = 2.5;


        int r1 = b1 + s1; // оба расширяются до int
        long r2 = i1 + l1; // int->long
        float r3 = l1 + f1; // long->float
        double r4 = f1 + d1; // float->double


        char ch = 'A';
        int r5 = ch + 1; // ch->int (код символа)


        System.out.println("byte + short = int: " + r1);
        System.out.println("int + long = long: " + r2);
        System.out.println("long + float = float: " + r3);
        System.out.println("float + double = double: " + r4);
        System.out.println("'A' + 1 = " + r5);


        byte b2 = 10;
        byte b3 = 20;
        // byte sum = b1 + b2; // ошибка компиляции — результат int
        byte sum = (byte)(b2 + b3); // корректно с приведением
        System.out.println("byte + byte = int (но можно привести к byte)" + sum);

        // Практика 6
        int i = 100;
        byte b = (byte) i; // 100 -> byte 100


        int big = 1_000_000;
        short s = (short) big; // потеря старших бит


        double d = 123.456;
        int id = (int) d; // дробная часть отброшена -> 123


        long L = 260;
        byte b4 = (byte) L; // 260 mod 256 = 4 -> (byte)260 == 4


        System.out.println("(byte)100 = " + b);
        System.out.println("(short)1_000_000 = " + s);
        System.out.println("(int)123.456 = " + id);
        System.out.println("(byte)260 = " + b4);
    }
}

// Практика 8
interface Drivable {
    void drive();
}

class Car implements Drivable {
    @Override
    public void drive() {
        System.out.println("Car is driving");
    }
}


public class Main {
    // Практика 2
    public static void printName() {
        System.out.println("\u041B\u0435\u043E\u043D\u0438\u0434");
    }

    // Практика 3
    /*
    int a = 1;
    {
        int b = 2;
    }
    int c = a + b;
    Переменная b объявлена во внутреннем блоке и имеет область видимости внутри этого блока
    Поэтому после "}" этой переменной не существует. Следовательно, её использование в
    "int c = a + b;" выдаст ошибки (компиляции - cannot find symbol: variable b)
     */

    // Практика 4
    public static void examples() {
        String s = "Number: ";
        int x = 10;
        Integer xi = 20;
        Object obj = new Object();

        System.out.println(s + x); // "Number: 10"
        System.out.println("Sum = " + (x + xi)); // "Sum = 30"
        System.out.println(1 + 2 + " plus " + 3 + 4); // "3 plus 34" тк 3 и 4 прибавляются уже к строке
        System.out.println("object: " + obj); // вызывает obj.toString()
    }

    // Практика 7
    /*
    int a = 120;
    byte b = a + 10;
    byte c = (byte)(a + 10);
    byte d = a + 1;
    Выражения a + 10 и a + 1 вычисляются как int (поскольку a — int и литерал 10/1 — int).
    Нельзя присвоить int в byte без явного приведения — поэтому строки
    byte b = a + 10;
    byte d = a + 1;
    приведут к ошибке компиляции
    byte c = (byte)(a + 10); — допустимо. Значение a + 10 = 130 (int). Приведение (byte)130
    даёт значение: 130 мод 256 = 130; как знаковый байт это 130 - 256 = -126.
    Следовательно, c == -126.
     */

    // Практика 8
    public static void printList(List<String> lst) {
        for (var item : lst) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        System.out.println("Практика 1");
        TypesExamples.examples();
        System.out.println("Практика 2");
        printName();
        System.out.println("Практика 4");
        examples();
        System.out.println("Практика 5 и 6");
        MixedArithmetic.examples();
        System.out.println("Практика 8");
        var list = new ArrayList<String>();
        
        list.add("Hello");
        list.add("World");

        printList(list);
        var n = 10; // int
        var text = "hello"; // String
        var car = new Car(); // Car
        Drivable dr = car; // ok


        System.out.println("var n = " + n);
        System.out.println("var text = " + text);
    }
}
