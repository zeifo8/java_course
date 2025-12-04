public class Main {
    public static void main(String[] args) {
        /// Конструктор без аргументов
        try {
            throw new MyException();
        } catch (MyException e) {
            System.out.println("Поймано исключение без сообщения: " + e);
        }

        // Конструктор с сообщением
        try {
            throw new MyException("Ошибка: сообщение передано");
        } catch (MyException e) {
            System.out.println("Поймано исключение с сообщением: " + e);
        }

        // Конструктор с сообщением и причиной
        try {
            Exception cause = new Exception("Причина ошибки");
            throw new MyException("Ошибка с причиной", cause);
        } catch (MyException e) {
            System.out.println("Поймано исключение с сообщением и причиной: " + e);
        }
    }
}
