public class Main {
    public static void main(String[] args) {
        // Практика 1
        // Базовые типы
        int a = 10, b = 3;
        double x = 5.5, y = 2.0;
        boolean flag1 = true, flag2 = false;
        String s1 = "Hello", s2 = "World";

        // Присваивание и составные операторы
        a = 7;
        System.out.println("a = " + a);
        a += 3; // 10
        System.out.println("a += 3 -> " + a);
        a -= 2; // 8
        System.out.println("a -= 2 -> " + a);
        a *= 4; // 32
        System.out.println("a *= 4 -> " + a);
        a /= 8; // 4
        System.out.println("a /= 8 -> " + a);
        a %= 3; // 1
        System.out.println("a %= 3 -> " + a);

        // Тернарный оператор
        int res = (a == 1) ? 100 : 200; // 100
        System.out.println("(a == 1) ? 100 : 200 -> " + res);

        // Логические ||
        boolean or = flag1 || flag2;
        System.out.println("true || false -> " + or);

        // Логические &&
        boolean and = flag1 && flag2;
        System.out.println("true && false -> " + and);

        // Побитовые | ^ &
        int bitOr  = 5 | 3; // 101 | 011 = 111 (7)
        System.out.println("5 | 3 -> " + bitOr);
        int bitXor = 5 ^ 3; // 110 (6)
        System.out.println("5 ^ 3 -> " + bitXor);
        int bitAnd = 5 & 3; // 001 (1)
        System.out.println("5 & 3 -> " + bitAnd);

        // ==, !=
        boolean eqNum = (a == b);
        System.out.println("1 == 3 -> " + eqNum);
        boolean eqStr = (s1 == s2); // сравнение ссылок, не содержимого!
        System.out.println("s1 == s2 -> " + eqStr);

        // > >= < <=
        boolean comp = a > b;
        System.out.println("1 > 3 -> " + eqNum);

        // Сдвиги >> >>> <<
        int shift1 = 8 >> 1; // 4
        System.out.println("8 >> 1 -> " + shift1);
        int shift2 = 8 >>> 1; // 4 (для положительных одинаково) - заполняет нулями
        System.out.println("8 >>> 1 -> " + shift2);
        int shift3 = 3 << 2; // 12
        System.out.println("3 << 2 -> " + shift3);

        // + и -
        int add = a + b;
        System.out.println("a + b -> " + add);
        double sub = x - y;
        System.out.println("x - y -> " + sub);

        // * / %
        double mul = x * y;
        System.out.println("x * y -> " + mul);
        double div = x / y;
        System.out.println("x / y -> " + div);
        int mod = a % b;
        System.out.println("a % b -> " + mod);

        // ++ и -- (префикс и постфикс)
        int k = 5;
        int prefix = ++k;  // k=6, prefix=6
        System.out.println("++k -> " + prefix);
        int postfix = k++; // postfix=6, k=7
        System.out.println("k++ -> " + postfix);

        // ~ и !
        int notBits = ~5;  // побитовое отрицание
        System.out.println("~5 -> " + notBits);
        boolean not = !flag1;
        System.out.println("not = !flag1 -> " + (not = !flag1));

        // () и []
        int arr[] = {1,2,3};
        int t = arr[(1 + 1)];
        
        // String: + и += → конкатенация
        String s = "Hello";
        s += " Java"; // "Hello Java"
        System.out.println("s += \" Java\" -> " + s);
        String ss = s1 + " " + s2; // "Hello World"
        System.out.println("s1 + \" \" + s2" + ss);

        // Практика 2
        Object o1 = "text";
        Object o2 = null;
        System.out.println("o1 instanceof String -> " + (o1 instanceof String));
        System.out.println("o1 instanceof Object -> " + (o1 instanceof Object));
        System.out.println("o2 instanceof String -> " + (o2 instanceof String)); // всегда false
    }
}
