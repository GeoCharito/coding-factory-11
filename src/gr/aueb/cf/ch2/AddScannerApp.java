package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει δύο ακεραίους απο το stdin (keyboard)
 * και υπολογίζει το άθροισμα και το εκτυπώνει.
 */

public class AddScannerApp {

    public static void main(String[] args) {

        // Δηλωση και Αρχικοποιηση μεταβλητων
        Scanner scanner = new Scanner(System.in); // standard input
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        //Input
        System.out.println("Εισαγετε δυο ακεραίους");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        // Process - Επεξεργασια δεδομενων
        sum = num1 + num2;

        // Εκτυπωση αποτελεσματων
        System.out.printf("Το άθροισμα των %d και %d ειναι %d", num1, num2, sum);

    }

}
