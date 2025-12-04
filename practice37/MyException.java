public class MyException extends Exception {

    // Конструктор без аргументов
    public MyException() {
        super();
        System.out.println("К-тор MyException без параметров");
    }

    // Конструктор с сообщением
    public MyException(String message) {
        super(message);
        System.out.println("К-тор MyException с сообщением: " + message);
    }

    // Конструктор с сообщением и причиной
    public MyException(String message, Throwable cause) {
        super(message, cause);
        System.out.println("К-тор MyException с сообщением: " + message + " и причиной: " + cause.getMessage());
    }
}
