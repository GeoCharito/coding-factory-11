package gr.aueb.cf.ch2;

import java.util.Scanner;
/**
 *  Ο χρήστης δίνει ένα ακέραιο ποσό σε ευρώ και
 *  το πρόγραμμα το μετατρέπει σε δολάρια ΗΠΑ με
 *  βάση μία ισοτιμία. Έστω 1 Ευρώ = 99 USA cents.
 *
 *  Για παράδειγμα, αν ο χρήστης δώσει 100 ευρώ, τότε
 *  τα συνολικά USA cants είναι 9900 και αυτό αντιστοιχεί
 *  σε 99 USA Dollars και 0 USA cents.
 */

public class EuroToUsdConverter {
    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταβλητών
        final int PARITY = 99;
        final int CENTS_PER_DOLLAR = 100;

        Scanner in=new Scanner(System.in);
        int inputEuros = 0;
        int totalUsdCents = 0;
        int usaDollars = 0;
        int usaCents = 0;


        System.out.println("Εισάγετε Ευρώ: ");
        inputEuros = in.nextInt();

        // Process
        totalUsdCents = inputEuros * PARITY;
        usaDollars = totalUsdCents / CENTS_PER_DOLLAR;
        usaCents = totalUsdCents % CENTS_PER_DOLLAR;

        // Εκτύπωση αποτελέσματος
        System.out.printf("%d Ευρώ = %d USA Dollar και %d USA cents", inputEuros, usaDollars, usaCents);


    }
}
