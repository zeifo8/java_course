public class Main {
    public static void main(String[] args) {
        // Практика 1

        // Целочисленные
        byte b = 2; // И другие целочисленные типы: short, int, char и тд
        switch(b) {
            case 1: System.out.println("b=1"); break;
            case 2: System.out.println("b=2"); break;
            default: System.out.println("b!=1,2");
        }

        // Enum
        enum Day { MON, TUE, WED }
        Day today = Day.MON;
        switch(today) {
            case MON: System.out.println("Monday"); break;
            case TUE: System.out.println("Tuesday"); break;
            default: System.out.println("Other day");
        }

        // String
        String color = "red";
        switch(color) {
            case "red": System.out.println("Red"); break;
            case "blue": System.out.println("Blue"); break;
            default: System.out.println("Other color");
        }

        // Классы обёртки
        Integer i = 2;
        switch(i) {
            case 1: System.out.println("i=1"); break;
            case 2: System.out.println("i=2"); break;
            default: System.out.println("Other i");
        }

        // Практика 2
        /*
        Отсутствие break вызывает выполнение всех последующих case до ближайшего break,
        что иногда используется намеренно для комбинированных действий

        В данном случае, при выполнении case 2,
        выполнится и case 3, не зависимо от того, выполнены ли его условия
        */
    }
}
