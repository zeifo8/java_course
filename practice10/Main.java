import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Практика 1
        /*
        После выполнения a1 = a2, обе переменные ссылаются на один и тот же массив. Старый массив a1 больше не доступен.
        (если на него не осталось других ссылок)
         */

        // Практика 2
        int[] arr = {5, 2, 8, 1, 9};

        // toString
        System.out.println("\nArrays.toString(arr): " + Arrays.toString(arr));

        // sort
        Arrays.sort(arr);
        System.out.println("После Arrays.sort(arr): " + Arrays.toString(arr));

        // binarySearch (массив должен быть отсортирован)
        int index = Arrays.binarySearch(arr, 8);
        System.out.println("Arrays.binarySearch(arr, 8) -> " + index);

        // equals
        int[] arr2 = {1,2,5,8,9};
        System.out.println("Arrays.equals(arr, arr2) -> " + Arrays.equals(arr, arr2));

        // compare (сравнение массивов лексикографически) - если равны то 0, >0 - первый больше, <0 - первый меньше
        int[] arr3 = {1,2,5,8,10};
        System.out.println("Arrays.compare(arr, arr3) -> " + Arrays.compare(arr, arr3));
    }
}
