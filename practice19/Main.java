enum Planet {
    MERCURY(3.30e23),
    VENUS(4.87e24),
    EARTH(5.97e24),
    MARS(6.42e23);

    private final double mass;

    Planet(double mass) {
        this.mass = mass;
        System.out.println("Инициализация " + name());
    }

    public double getMass() {
        return mass;
    }
}

enum TrafficLights {
    RED(30),
    YELLOW(5),
    GREEN(25);

    private final int duration;

    TrafficLights(int duration) {
        this.duration = duration;
    }

    // Дополнительный метод
    public void showMessage() {
        switch (this) {
            case RED -> System.out.println("Стойте " + duration + " секунд");
            case YELLOW -> System.out.println("Готовьтесь " + duration + " секунд");
            case GREEN -> System.out.println("Двигайтесь " + duration + " секунд");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Практика 1
        Planet p = Planet.EARTH;

        // Практика 2
        TrafficLights.RED.showMessage();
    }    
}
