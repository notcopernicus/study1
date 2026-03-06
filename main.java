import java.util.Random;

public class main {
    public static void main(String[] args) {
        // Define integer array size
        int[] arr = new int[5];
        // Define random object
        Random rand = new Random();
        // Populate array
        for (int i = 0; i < arr.length; i++) {
            // Set the current index equivalent to our random number
            arr[i] = rand.nextInt(100 + 1);
        }

        // Print the unsorted array
        System.out.println("Unsorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Call bubble sort on our array
        bubbleSort(arr);

        // Print the sorted array
        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    // Bubble sort method
    public static void bubbleSort(int[] arr) {
        // Let n represent length of array
        int n = arr.length;
        // Did we swap adjacent values? true or false
        boolean swapped;

        for (int pass = 0; pass < n - 1; pass++) {
            swapped = false;
            for (int i = 0; i < n - 1 - pass; i++) {
                if (arr[i] > arr[i + 1]) {
                    // Define a temp variable to store our current integer
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            // No swaps found so array must be sorted
            if (!swapped) break;
        }
    }
}
