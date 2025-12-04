import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class MyResource implements AutoCloseable {
    @Override
    public void close() {
        System.out.println("Ресурс закрыт!");
    }
    public void doSomething() {
        System.out.println("Работаем с ресурсом");
    }
}

public class Main {
    public static void main(String[] args) {
        // Практика 1
        try (FileInputStream fis = new FileInputStream("input.txt")) { // FileInputStream — подкласс InputStream
            int b;
            while ((b = fis.read()) != -1) { // read() возвращает int 0–255, или -1 при EOF
                System.out.print((char)b);
            }
            System.out.print("\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Практика 2
        try (FileOutputStream fos = new FileOutputStream("output.txt")) {
            String s = "Hello, Leonid!";
            for (char c : s.toCharArray()) {
                fos.write(c); // write(int) записывает один байт
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Практика 3
        /*
        InputStream и OutputStream работают с байтами
        Reader и Writer работают с символами (char), поддерживают кодировки в том числе юникод
         */

        // Практика 4
        /* 
        Интерфейс AutoCloseable позволяет объекту автоматически закрываться в try-with-resources - подобие RAII но только для try
        */
        try (MyResource r = new MyResource()) {
            r.doSomething();
        }   
    }
}
