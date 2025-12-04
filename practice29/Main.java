import java.util.ArrayList;
import java.util.List;

class A {
    void run() { }
}

class B extends A {
    // Аннотация показывает, что метод должен переопределять метод суперкласса
    // или интерфейса
    @Override
    void run() { // корректное переопределение
        System.out.println("Running");
    }
}

public class Main {
    // Помечает элемент как устаревший, не рекомендованный к использованию
    @Deprecated
    static void oldMethod() { }

    void newMethod() { }

    // Указывает компилятору не показывать определённые предупреждения
    @SuppressWarnings({"rawtypes", "unchecked"})
    void test() {
        List raw = new ArrayList();   // raw type — предупреждение
        List<String> list = raw;      // подавляем предупреждение
    }
    
    public static void main(String[] args) {
        oldMethod(); // Предупреждение
    }
}
