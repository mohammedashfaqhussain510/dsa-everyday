/**
 * Bubble sort logic
 */
public class BubbleSort {

    /**
     * Main method where the execution starts
     */
    static void main() {

        int[] arr = {
                64, 34, 25, 12, 22, 11, 90
        };

        IO.println("Before sorting: ");

        for (int num : arr) {
            IO.print(num + " ");
        }

        bubbleSort(arr);

        System.out.println("\nAfter sorting:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    /**
     * sorting of an array
     * @param arr array to be sorted
     */
    private static void bubbleSort(int[] arr) {

        int n = arr.length;

        // This loop will make sure we are running till size - 1
        for (int i = 0; i < n - 1; i++) {

            // actual loop where the logic happens
            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    // helper method for swapping
                    swap(arr, j);
                }
            }
        }
    }

    /**
     * Swapping of an element
     *
     * @param arr array of integers
     * @param j   index to compare with the w=next index and perform swap
     */
    private static void swap(int[] arr, int j) {

        int temp = arr[j];
        arr[j] = arr[j + 1];
        arr[j + 1] = temp;
    }

}
