public class Main {
    public static void main(String[] args) {

        try {
            System.out.println("Сейчас будет деление на ноль...");
            int x = 10 / 0;  // ArithmeticException будет пойман
        } catch (ArithmeticException e) {
            System.out.println("Поймано исключение: " + e);
        }

        System.out.println("\nСейчас будет обращение к null...");

        String s = null;
        System.out.println(s.length()); // NullPointerException НЕ будет пойман => аварийное завершение

        System.out.println("Эта строка никогда не выполнится");
    }
}
