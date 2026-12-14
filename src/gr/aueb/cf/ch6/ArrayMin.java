package gr.aueb.cf.ch6;

/**
 * Βρίσκει το ελάχιστο στοιχείο ενός πίνακα.
 */
public class ArrayMin {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 1, 3, 12};
        int minPosition = 0;
        int maxPosition = 0;

        minPosition = getMinPosition(arr);

        System.out.println("Το μικρότερο στοιχείο του πίνακα είναι " + arr[minPosition] +
                " στην θέση " + (minPosition + 1));

        maxPosition = getMaxPosition(arr);

        System.out.println("Το μεγαλύτερο στοιχείο του πίνακα είναι " + arr[maxPosition] +
                " στην θέση " + (maxPosition + 1));
    }

    public static int getMinPosition(int[] arr) {
        int minPosition = 0;
        int minValue = arr[minPosition];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }
        return minPosition;
    }

    public static int getMinPositionV2(int[] arr) {
        int minPosition = 0;
        int minValue = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }
        return minPosition;
    }

    public static int getMaxPosition(int[] arr) {
        int maxPosition = 0;
        int maxValue = arr[maxPosition];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxPosition = i;
                maxValue = arr[i];
            }
        }
        return maxPosition;
    }

    public static int getMaxPositionV2(int[] arr) {
        int maxPosition = 0;
        int maxValue = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxPosition = i;
                maxValue = arr[i];
            }
        }
        return maxPosition;
    }
}
