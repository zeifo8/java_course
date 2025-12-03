public class Main {
    public static void main(String[] args) {
        // Практика 1
        int w = 0;
        while(true) { 
            w++;
        }

        int dw = 0;
        do {
            dw++;
        } while(true);

        // Практика 2
        for(int i = 0; i < 10; i++) {
            if(i == 2) continue; // пропускаем итерацию i==2
            if(i == 5) break;    // прерываем цикл на i==5
            System.out.println("i = " + i);
        }
    }
}
