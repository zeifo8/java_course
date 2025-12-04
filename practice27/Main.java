interface Shape {

    // Вложенный класс (автоматически public static тк в интерфейсе)
    class Point {
        public int x, y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void print() {
            System.out.println("(" + x + ", " + y + ")");
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Shape.Point p = new Shape.Point(10, 20); // Обращаемся через имя интерфейса
        p.print(); // (10, 20)
    }
}