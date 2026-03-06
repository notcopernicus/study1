public class bubbleSort {

            
    public static void bubbleSortt (int a []) {
        int n = a.length;
        boolean swapped = false;
        for (int pass = 0; pass < n - 1; pass++) {
            for (int i = 0; i < n - 1 - pass; i++) {
                int temp = a[i];
                if (a[i] > a[i+1])
                {
                    a[i] = a[i+1];
                    a[i+1] = temp;
                    swapped = true; //dont forget to make swapped equal true
                }
            
            }
            if (!swapped) break;
        }
        
    }

    public static void selectionSort (int [] a) {
        // loop through our array values
        for (int i = 0; i < a.length; i++) {
            // initiate our min index to i initially
            int minIndex = i; 
            // loop through our arr via int j = i + 1
            for (int j = i + 1; j < a.length; j++) {
                // look for adjacent numbers that may be less than our min Index
                if (a[j] < a[minIndex]) {
                    // if found minIndex is set to j
                    minIndex = j;
                }
                
            }
            swap(a, i, minIndex);
        }
        
        // if we find a value that is greater than our minIndex we will replace it
        
    }
    public static void main(String[] args) {
        // Create an array to sort
        int[] a = {111110, 12, 1111, 16};
        // Call bubbleSort and print the sorted array
        bubbleSort(a);
        System.out.println("Sorted array: ");
        for (int num : a) {
            System.out.print(num + " ");
        }
    }
}