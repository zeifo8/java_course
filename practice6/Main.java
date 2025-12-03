public class Main {
    public static void main(String[] args) {

        // Практика 1
        System.out.println("Практика 1");
        Integer dec1 = Integer.decode("12"); // десятичное
        Integer dec2 = Integer.decode("0xC"); // шестнадцатеричное
        Integer dec3 = Integer.decode("014"); // восьмеричное
        // Аналогично для других целочисленных типов Short.decode()...
        System.out.println("decode(\"12\") -> " + dec1);
        System.out.println("decode(\"0xC\") -> " + dec2);
        System.out.println("decode(\"014\") -> " + dec3);

        // Практика 2
        System.out.println("Практика 2");
        Boolean b1 = Boolean.valueOf(true);
        Boolean b2 = Boolean.valueOf("true");
        Boolean b3 = Boolean.parseBoolean("true"); // возвращает boolean и происходит автоупаковка
        Boolean b4 = Boolean.TRUE;
        Boolean b5 = Boolean.FALSE;
        System.out.println("Boolean.valueOf(true) -> " + b1);
        System.out.println("Boolean.valueOf(\"true\") -> " + b2);
        System.out.println("Boolean.parseBoolean(\"true\") -> " + b3);
        System.out.println("Boolean.TRUE -> " + b4);
        System.out.println("Boolean.FALSE -> " + b5);

        // Автоупаковка
        Boolean b6 = false;
        // Автораспаковка
        boolean b7 = b6;

        // Практика 3
        System.out.println("Практика 3");
        Integer nullInt = null;
        try {
            int x = nullInt; // распаковка null
        } catch (NullPointerException e) {
            System.out.println("NullPointerException при unboxing nullInt");
        }

        // Практика 4
        /*
        Полученный результат:
        // Сравнение ссылок:
        true
        true
        false
        // Сравнение по значению
        true
        true
        true
        / Сравнение ссылок:
        true
        true
        true
        // Сравнение по значению
        true
        true
        true

        Объяснение: IntegerCache хранит объекты для значений -128..127,
        чтобы при автоупаковке часто используемых чисел возвращать один объект.
        Поэтому при int i1 = 127; 
        (a2 == b2) даёт true
        */
    }
}
