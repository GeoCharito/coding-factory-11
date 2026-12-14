package gr.aueb.cf.ch6;

public class ArrayCircularRotation {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4};
        int[] resultRight = shiftRightBy(arr1, 1);
        int[] resultLeft = shiftLeftBy(arr1, 1);

        for (int i : resultRight) {
            System.out.print(i);
        }

        System.out.println();

        for (int i : resultLeft) {
            System.out.print(i);
        }
    }

    public static int[] shiftRightBy(int[] arr, int offset) {
        if (arr == null) return new int[0];
        if (offset < 0) return new int[0];

        int[] rotated = new int[arr.length];

        for (int i = 0; i < rotated.length; i++) {
            rotated[(i + offset) % rotated.length] = arr[i];
        }
        return rotated;
    }

    public static int[] shiftLeftBy(int[] arr, int offset) {
        if (arr == null) return new int[0];
        if (offset < 0) return new int[0];

        int[] rotated = new int[arr.length];

        for (int i = 0; i < rotated.length; i++) {
            rotated[i] = arr[(i + offset) % rotated.length];
        }
        return rotated;
    }
}
