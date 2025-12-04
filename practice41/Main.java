import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            File file = new File("input.txt");
            Scanner scanner = new Scanner(file);

            // читаем файл по словам
            while (scanner.hasNext()) { // проверяем, есть ли ещё слово
                String word = scanner.next(); // читаем следующее слово
                System.out.println("Прочитано слово: " + word);
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + e.getMessage());
        }
    }
}
