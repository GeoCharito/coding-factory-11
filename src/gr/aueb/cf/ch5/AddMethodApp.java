package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει το άθροισμα δύο ακεραίων με τη
 * χρήση μεθόδου
 */
public class AddMethodApp {
    public static void main(String[] args) {
        int num1 = 0;
        int num2 = 0;
        int sum = 0;

        System.out.println("Εισάγετε δύο ακέραιους αριθμούς για πρόσθεση");
        Scanner input = new Scanner(System.in);
        num1 = input.nextInt();
        num2 = input.nextInt();

        sum = add(num1, num2);

        System.out.println("Το άθροισμα είναι: " + sum);

    }

    public static int add(int a, int b) {

        /*// Δήλωση και αρχικοποίηση μεταβλητών
        int sum = 0;

        // Process
        sum = a + b;

        // Επιστροφή αποτελέσματος
        return sum;*/

        return a + b;
    }
}
