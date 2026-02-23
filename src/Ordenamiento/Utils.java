package src.Ordenamiento;

public class Utils {

    public static <T extends Number> T[] ordena(T[] vector) {
        if (vector == null || vector.length <= 1) return vector;
        quickSort(vector, 0, vector.length - 1);
        return vector;
    }

    private static <T extends Number> void quickSort(T[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static <T extends Number> int partition(T[] arr, int low, int high) {
        double pivot = arr[high].doubleValue();
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j].doubleValue() < pivot) {
                i++;
                T temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        T temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static <T> void imprimir(T[] vector) {
        for (T elemento : vector) {
            System.out.print(elemento + " ");
        }
        System.out.println();
    }
}