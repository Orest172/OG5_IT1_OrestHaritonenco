public class MergeSort {

    public static void mergeSort(long[] array) {
        
	   if (array.length <= 1) {
		return;
   }

        int mid = (array.length)  / 2;
        long[] left = new long[mid];
        long[] right;

        if (array.length % 2 == 0) {
            right = new long[mid];
        } else {
            right = new long[mid + 1];
        }

        // Kopiere die Elemente in die linken und rechten Arrays
        for (int i = 0; i < mid; i++) {
            left[i] = array[i];
        }
        for (int i = mid; i < array.length; i++) {
            right[i - mid] = array[i];
        }
        
        // Rekursiver Aufruf für die beiden Hälften
        mergeSort(left);
        mergeSort(right);
        
        // Merging der sortierten Hälften
        merge(array, left, right);
    }

    

public static void merge(long[] array, long[] left, long[] right) {
        int i = 0, j = 0, k = 0;

        // Merging der beiden Arrays
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                array[k++] = left[i++];
            } else {
                array[k++] = right[j++];
            }
        }

        // Kopiere die verbleibenden Elemente von left
        while (i < left.length) {
            array[k++] = left[i++];
        }

        // Kopiere die verbleibenden Elemente von right
        while (j < right.length) {
            array[k++] = right[j++];
        }
    }

    public static void main(String[] args) {
        long[] array = {38, 27, 43, 3, 9, 82, 10};
        mergeSort(array);
        
        // Ausgabe des sortierten Arrays
        for (long num : array) {
            System.out.print(num + " ");
        }
    }
}
