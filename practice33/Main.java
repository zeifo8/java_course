import java.util.Date;
import java.util.Formatter;

public class Main {
    public static void main(String[] args) {
        // Практика 1
        Formatter f = new Formatter();

        f.format("Символ: %c%n", 'A'); // %c - символ
        f.format("Целое число: %d%n", 123); // %d - целое
        f.format("Процент: %% завершено%n"); // %% - печать символа %
        f.format("Строка: %s%n", "abc"); // %s - строка
        f.format("Строка в верхнем регистре: %S%n", "abc"); // %S - строка, но в upper-case

        System.out.println(f.toString());
        

        // Практика 2
        /*
        Метод flush() используется для принудительной отправки буферизованных данных в поток вывода
        Гаранитирует, что вся информация будет записана немедленно
         */

        // Практика 3
        Date now = new Date();

        f.format("Секунды: %tS%n", now); // %tS - секунды
        f.format("Минуты: %tM%n", now); // %tM - минуты
        f.format("Час (24ч): %tH%n", now); // %tH - часы 00–23
        f.format("Название месяца: %tB%n", now); // %tB - месяц прописью
        f.format("Год (4 цифры): %tY%n", now); // %tY - полный год
        
        System.out.println(f.toString());
        f.close();
    }
}
