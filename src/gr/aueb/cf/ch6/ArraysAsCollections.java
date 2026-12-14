package gr.aueb.cf.ch6;

import java.util.Arrays;

/**
 * Βασικές πράξεις σε συλλογές όπως οι πίνακές:
 *  - Filtering
 *  - Mapping
 *  - Reduce
 */
public class ArraysAsCollections {

    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 1, 3, 12};

        for (int i = 0; i < filterEven(arr).length; i++) {
            System.out.print(filterEven(arr)[i] + " ");
        }

        System.out.println();

        for (int i = 0; i < arr.length; i++) {
            System.out.print(mapToDouble(arr)[i] + " ");
        }

        System.out.println();

        System.out.println(sum(arr));
        System.out.println(avg(arr));


    }

    /**
     * Επιστρέφει πίνακά με τους ζυγούς αριθμούς ενός πίνακά
     *
     * @param arr       the input array
     * @return          the new array with even of input array
     */
    public static int[] filterEven(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int[] arrayToReturn = new int[arr.length];
        int count = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                arrayToReturn[count++] = num;
            }
        }
        return Arrays.copyOf(arrayToReturn, count);
    }

    /**
     *  Επιστρέφει πίνακα διπλασιάζοντας τα στοιχεία ενός πίνακά
     *
     * @param arr       the input array
     * @return          the array with doubles of input array
     */
    public static int[] mapToDouble(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        int[] arrayToReturn = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            arrayToReturn[i] = arr[i] * 2;
        }
        return arrayToReturn;
    }

    /**
     *  Επιστρέφει το άθροισμα ενός πίνακα
     *
     * @param arr       the input array
     * @return          the sum of elements from input array
     */
    public static int sum(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        int sum = 0;

        for (int i : arr) {
            sum += i;
        }
        return sum;
    }

    /**
     * Επιστέφει τον μέσο όρο των στοιχείων ενός πίνακα
     *
     * @param arr       the input array
     * @return          the average of elements from input array
     */
    public static double avg(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        return  (sum(arr)) / (double)arr.length;
    }

    /**
     * Ελέγχει όλα τα στοιχεία ενός πίνακα αν είναι όλοι άρτιοι
     *
     * @param arr       the input array
     * @return          true if all even or false if not
     */
    public static boolean areaAllEven(int[] arr) {
        if (arr == null || arr.length == 0) return false;
        for (int num : arr) {
            if (num % 2 != 0) return false;
        }
        return true;
    }

    /**
     *  Ελέγχει έστω και ένα στοιχείο ενός πίνακα αν είναι άρτιο
     * @param arr       the input array
     * @return          true if one even or false if not
     */
    public static boolean isAnyEven(int[] arr) {
        if (arr == null || arr.length == 0) return false;
        for (int num : arr) {
            if (num % 2 == 0) return true;
        }
        return false;
    }
}
