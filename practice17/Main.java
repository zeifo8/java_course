import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Wrapper<T> {
    private T item;
    Wrapper(T item) { this.item = item; }
    public T get() { return item; }
}

public class Main {
    // 
    static void producerExample(List<? extends Number> src) {
        Number n = src.get(0);  // можно читать Number
        System.out.println("read: " + n);
        // src.add(5); // нельзя изменять
    }

    static void consumerExample(List<? super Integer> dst) {
        dst.add(42); // можно добавить Integer
        Object o = dst.get(0); // читается только как Object
        System.out.println("wrote and read as Object: " + o);
    }

    public static void main(String[] args) {
        // Практика 1
        Wrapper<Integer> wi = new Wrapper<>(10);
        Object o = wi;

        System.out.println(o instanceof Wrapper);
        System.out.println(o instanceof Wrapper<?>);
        // System.out.println(o instanceof Wrapper<Integer>); // компилятор не даст из-за стирания типов

        if (o instanceof Wrapper<?>) {
            Wrapper<?> w = (Wrapper<?>) o; // безопасное приведение
            System.out.println("value = " + w.get());
        }

        // Практика 2
        /*
        Основное правило - P - Producer Extends, C - Consumer Super:
        <? extends T> - подходит тип T и его подклассы.
        Из-за этого компилятор позволят только читать такие классы, тк они все представимы в виде T

        <? super T> - подходит тип T и его суперклассы.
        Из-за этого компилятор позволят только изменять элементы с такими типами, ведь записывая в такой элемент тип T
        компилятор сможет неявно привести T к его суперклассу. Но тк Object - суперкласс любого класса, то как Object мы можем прочитать элемент
         */
        List<Integer> ints = new ArrayList<>(Arrays.asList(1,2,3));
        List<Number> nums = new ArrayList<>();
        List<Object> objs = new ArrayList<>();

        producerExample(ints);     // ok
        consumerExample(nums);     // ok
        consumerExample(objs);     // ok
    }
}