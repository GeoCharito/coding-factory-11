package gr.aueb.cf.ch6;

/**
 * Jagged arrays: πίνακές με διαφορετική διάστασή σε κάθε γραμμή.
 */
public class JaggedArrays {
    public static void main(String[] args) {
        int[][] arr = new int[3][];
        int[][] arr2 = new int[3][];
        arr[0] = new int[5];
        arr[1] = new int[10];
        arr[2] = new int[6];
        arr2[0] = new int[]{1, 2, 3, 4, 5};
        arr2[1] = new int[]{6, 7, 8};
        arr2[2] = new int[]{9, 10, 11, 12, 13, 14};

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        for (int[] row : arr2) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

    }
}
