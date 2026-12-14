package gr.aueb.cf.ch6;

/**
 * Έστω οτι αναπαριστούμε μεγάλους ακέραιους σε μορφή πίνακά.
 * Θέλουμε να προσθέσουμε τη μονάδα.
 */
public class AddOneApp {
    public static void main(String[] args) {
        int[] bigNum = {9, 9, 9, 9, 9};
        int[] result = addOne(bigNum);

        for (int i : result) {
            System.out.print(i);
        }

    }

    public static int[] addOne(int[] arr) {
        int[] arrOut = new int[arr.length + 1];
        int carry = 1;
        int sum = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            sum = arr[i] + carry;
            arrOut[i + 1] = sum % 10;
            carry = sum / 10;
        }
        if (carry == 1) {
            arrOut[0] = carry;
        }
        return arrOut;
    }
}
