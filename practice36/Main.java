class Ex1 extends Exception {}
class Ex2 extends Ex1 {}
class Ex3 extends Ex2 {}

public class Main {
    static void age(int x){
        if(x <= 0){
            throw new IllegalArgumentException("Возрастр должен быть положительным");
        }
        else{
            int res = x / 0;
        }
    }

    public static void main(String[] args) {
        // Практика 1
        try{
            age(-1);
        }catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Поймано одно из двух исключений: " + e.getClass().getSimpleName());
        }
        try{
            age(5);
        }catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Поймано одно из двух исключений: " + e.getClass().getSimpleName());
        }

        try {
            throw new Ex3(); // Самое сецифичное исключение
        // Сначала обрабатываем самое специфичное тк иначе самое специфичное исключение попадёт в блок с более обобщённым
        } catch (Ex3 e) {
            System.out.println("Пойман Ex3");
        } catch (Ex2 e) {
            System.out.println("Пойман Ex2");
        } catch (Ex1 e) {
            System.out.println("Пойман Ex1");
        }

        // Практика 2
        /*
        final означает, что переменной e нельзя присвоить другое значение внутри catch-блока
        Это просто делает переменную e неизменяемой, то есть нельзя написать
        e = new Exception(); внутри catch в примере
         */
    }
}
