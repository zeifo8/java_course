import java.util.StringJoiner;

public class Main {
    public static void main(String[] args) {
        // Практика 1
        String s = "  Hello, World!  ";

        // 1) length() - длина строки
        System.out.println("length: " + s.length()); // 17

        // 2) isEmpty() - пуста ли строка
        System.out.println("isEmpty: " + s.isEmpty()); // false

        // 3) charAt(index) - символ по индексу
        System.out.println("charAt(2): " + s.charAt(2)); // 'H' (индексация с 0)

        // 4) substring(beginIndex, endIndex) - подстрока [begin, end)
        System.out.println("substring(2,7): '" + s.substring(2, 7) + "'"); // "Hello"

        // 5) indexOf/lastIndexOf - поиск подстроки/символа
        System.out.println("indexOf(\"World\"): " + s.indexOf("World")); // позиция 'World'

        // 6) contains - содержит ли подстроку
        System.out.println("contains(\"World\"): " + s.contains("World")); // true

        // 7) replace(CharSequence, CharSequence) - заменяет все вхождения
        System.out.println("replace(\"World\", \"Mum\"): " + s.replace("World", "Mum"));

        // 8) toUpperCase / toLowerCase - регистры
        System.out.println("toUpperCase: " + s.toUpperCase());

        // 9) trim() - убирает пробелы по краям 
        System.out.println("trim(): '" + s.trim() + "'");

        // 10) equals - сравнение содержимого
        System.out.println("equals(\"Hello\")? " + "Hello".equals("Hello")); // true


        // Практика 2
        StringJoiner sj = new StringJoiner(", "); // разделитель ", "
        sj.add("one");
        sj.add("two");
        sj.add("three");
        System.out.println(sj.toString()); // "one, two, three"

        // Практика 3
        /*
        Тремя двойными кавычками выделяются текстовые блоки - многострочнеы строковые литералы,
        с помощью которых удобно работать, например с json - нет экранировани
         */
    }
}
