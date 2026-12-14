package gr.aueb.cf.ch6;

/**
 * Swaps two int with arrays.
 */
public class SwapArray {
    public static void main(String[] args) {

    }

    /**
     * Δέχεται πίνακα δύο στοιχείων και τα κάνει swap.
     *
     * @param arr the input array.
     */
    public static void swap(int[] arr) {
        if (arr == null || arr.length != 2) return;

        int temp = arr[0];
        arr[0] = arr[1];
        arr[1] = temp;

    }
}
