package gr.aueb.cf.ch6;

/**
 * Ένας πίνακάς είναι συμμετρικός αν διαβάζεται το ίδιο
 * απο αριστερά προς τα δεξιά και απο τα δεξιά προς τα αριστερά.
 * Για παράδειγμά ο πίνακάς {1,2,3,2,1} είναι συμμετρικός.
 * Και ο πίνακάς {1,2,3,3,2,1} είναι συμμετρικός.
 */
public class ArraySymetric {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 1};
        int[] arr2 = {1, 2, 3, 3, 2, 1};
        int[] arr3 = {1, 2, 3, 4, 2, 1};

        System.out.println(isArraySymmetric(arr));
        System.out.println(isArraySymmetric(arr2));
        System.out.println(isArraySymmetric(arr3));

        System.out.println(isArraySymmetricV2(arr));
        System.out.println(isArraySymmetricV2(arr2));
        System.out.println(isArraySymmetricV2(arr3));

    }

    public static boolean isArraySymmetric(int[] arr) {
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            if (arr[i] != arr[j]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Ελέγχει αν είναι συμμετρικός ο πίνακας
     *
     * @param arr ο πίνακας ακέραιων.
     * @return true αν είναι συμμετρικός, false αλλιώς.
     */
    public static boolean isArraySymmetricV2(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            if (arr[i] != arr[arr.length - 1 - i]) {
                return false;
            }
        }
        return true;
    }
}
