package gr.aueb.cf.ch7;

/**
 * Δίνεται ένας πίνακά με τα υψη κεριών (π.χ [3,2,1,3]).
 * Μετρήστε πόσα κεριά έχουν το μέγιστο ύψος.
 *
 * Για παράδειγμά, είσοδος: [4,4,1,3]
 * Έξοδος: 2 (υπάρχουν 2 κεριά με ύψος 4, το μέγιστο ύψος είναι 4).
 */
public class Candles {
    public static void main(String[] args) {
        int candles[] = {4,4,2,3,7};
        int count = 0;

        count = countMaxHeight(candles);
        System.out.println(count);

    }
    public static int countMaxHeight(int[] arr) {
        int max = 0;
        int count = 0;

        max = findMaxValue(arr);

        for (int i : arr) {
            if (i == max) {
                count++;
            }
        }
        return count;
    }
    public static int findMaxValue(int[] arr) {
        int max = arr[0];
        for (int i : arr) {
            if (i > max) {
                max = i;
            }
        }
        return max;
    }
}
