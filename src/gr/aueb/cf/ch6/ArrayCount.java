package gr.aueb.cf.ch6;

import java.util.Scanner;

/**
 * Μετράει το πλήθος των εμφανίσεων ενός
 * ακεραίου μέσα σε ένα πίνακα
 */
public class ArrayCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 10, 5, 2, 10, 3, 5, 10};
        int value = 0;
        int count = 0;


        System.out.println("Εισαγετε εναν ακεραίο για αναζητηση: ");
        value = sc.nextInt();

        count = getCount(arr, value);

        if (count == -1) {
            System.out.println("Ο πίνακας δεν έχει στοιχεία.");
        } else {
            System.out.println("To " + value + " βρέθηκε " + count + " φορές.");
        }


    }

    /**
     * Υπολογίζει το πλήθος των εμφανίσεων ενός στοιχείου
     * σε ένα δοσμένο πίνακά.
     *
     * @param arr   the input array
     * @param value the value to count.
     * @return the count of occurrences of the value in the array.
     * or -1 if the array is null
     */
    public static int getCount(int[] arr, int value) {
        if (arr == null) return -1;
        int count = 0;

        for (int num : arr) {
            if (num == value) {
                count++;
            }
        }
        return count;
    }
}
