package gr.aueb.cf.ch6;

/**
 * Στο binary search ο πίνακας πρέπει να είναι ταξινομημένος.
 */
public class BinarySearch {

    public static void main(String[] args) {

    }

    public static int binarySearch(int[] arr, int low, int high) {
        if (arr == null || arr.length == 0) return -1;
        if (low < 0 || high > arr.length - 1) return -1;
        if (low > high) return -1;

        int mid = (low + high) / 2;

        if (arr[mid] == mid) return mid;
        else if (arr[mid] > mid) return binarySearch(arr, low, mid - 1);
        else return binarySearch(arr, mid + 1, high);
    }
}
