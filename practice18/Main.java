class DiscountCalculator {

    // Одна скидка
    public double applyDiscount(double price, double discount) {
        return price - discount;
    }

    // Несколько фиксированных скидок
    public double applyDiscount(double price, double... discounts) {
        double result = price;
        for (double d : discounts) {
            result -= d;
        }
        return result;
    }

    // Процентная скидка + фиксированные скидки
    public double applyDiscount(double price, int percent, double... extra) {
        double result = price - price * percent / 100.0;
        for (double d : extra) {
            result -= d;
        }
        return result;
    }
}

public class Main {
    public static void main(String[] args) {

        DiscountCalculator calc = new DiscountCalculator();

        double price = 1000;

        System.out.println(calc.applyDiscount(price, 100));

        System.out.println(calc.applyDiscount(price, 50, 20, 30));

        System.out.println(calc.applyDiscount(price, 10, 15, 5));
    }
}
