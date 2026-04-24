import java.util.Random;

public class QuickSortComparison {

    //  QuickSort clásico (pivote último)
    public static void quickSortClassic(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionClassic(arr, low, high);
            quickSortClassic(arr, low, pi - 1);
            quickSortClassic(arr, pi + 1, high);
        }
    }

    private static int partitionClassic(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    //  QuickSort con pivote en el medio
    public static void quickSortMiddle(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionMiddle(arr, low, high);
            quickSortMiddle(arr, low, pi - 1);
            quickSortMiddle(arr, pi + 1, high);
        }
    }

    private static int partitionMiddle(int[] arr, int low, int high) {
        int mid = (low + high) / 2;
        int pivot = arr[mid];

        // mover pivote al final
        swap(arr, mid, high);

        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    //  swap
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    //  generar arreglo aleatorio
    public static int[] generateArray(int size) {
        Random rand = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(100000);
        }
        return arr;
    }

    // main para pruebas
    public static void main(String[] args) {

        int[] sizes = {1000, 5000, 10000, 20000};

        for (int size : sizes) {

            int[] arr1 = generateArray(size);
            int[] arr2 = arr1.clone();

            long start1 = System.nanoTime();
            quickSortClassic(arr1, 0, arr1.length - 1);
            long end1 = System.nanoTime();

            long start2 = System.nanoTime();
            quickSortMiddle(arr2, 0, arr2.length - 1);
            long end2 = System.nanoTime();

            System.out.println("Tamaño: " + size);
            System.out.println("Clásico: " + (end1 - start1));
            System.out.println("Pivote medio: " + (end2 - start2));
            System.out.println("----------------------");
        }
    }
}
