public class Main {
    public static void main(String[] args) {
        // Практика 1

        StringBuilder sb = new StringBuilder("A");
        StringBuffer sbf = new StringBuffer("a");

        System.out.println("Начальные значения: " + sb);
        System.out.println("Начальные значения: " + sbf);

        // 1. append — добавление в конец
        sb.append("XYZ");
        sbf.append("xyz");
        System.out.println("После append: " + sb);
        System.out.println("После append: " + sbf);

        // 2. insert — вставка по индексу
        sb.insert(1, "_INS_");
        sbf.insert(1, "_ins_");
        System.out.println("После insert: " + sb);
        System.out.println("После insert: " + sbf);

        // 3. delete — удаление диапазона
        sb.delete(1, 6);
        sbf.delete(1, 6);
        System.out.println("После delete: " + sb);
        System.out.println("После delete: " + sbf);

        // 4. replace — замена диапазона
        sb.replace(0, 1, "HELLO");
        sbf.replace(0, 1, "hello");
        System.out.println("После replace: " + sb);
        System.out.println("После replace: " + sbf);

        // 5. reverse — разворот
        sb.reverse();
        sbf.reverse();
        System.out.println("После reverse: " + sb);
        System.out.println("После reverse: " + sbf);

        // 6. setCharAt — изменить символ по индексу
        sb.setCharAt(0, '*');
        sbf.setCharAt(0, '*');
        System.out.println("После setCharAt: " + sb);
        System.out.println("После setCharAt: " + sbf);

        // 7. capacity — емкость буфера
        System.out.println("Capacity: " + sb.capacity());
        System.out.println("Capacity: " + sbf.capacity());

        // 8. ensureCapacity — увеличить capacity
        sb.ensureCapacity(60);
        sbf.ensureCapacity(60);
        System.out.println("После ensureCapacity(60): " + sb.capacity());
        System.out.println("После ensureCapacity(60): " + sbf.capacity());

        // 9. charAt — получить символ
        System.out.println("charAt(0): " + sb.charAt(0));
        System.out.println("charAt(0): " + sbf.charAt(0));

        // 10. substring — извлечение подстроки
        System.out.println("substring(0,2): " + sb.substring(0, 2));
        System.out.println("substring(0,2): " + sbf.substring(0, 2));

        // Практика 2
        // Конструктор от String
        String s = "Hello";

        StringBuilder sb1 = new StringBuilder(s);
        StringBuffer sbf1 = new StringBuffer(s);

        // ToString
        String s1 = sb1.toString();
        s1 = sbf1.toString();

        //Конструктор StringBuffer от StringBuilder
        StringBuffer sbfFromSb = new StringBuffer(sb1);

        // Конструктор StringBuilder от StringBuffer
        StringBuilder sbFromSbf = new StringBuilder(sbf1);
    }
}
