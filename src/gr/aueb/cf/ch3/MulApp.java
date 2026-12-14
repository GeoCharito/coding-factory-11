package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Υπολογίζει το γινόμενο των
 * ακεραίων από το 1 ως τον αριθμό
 * που δίνει ο χρήστης.
 */
public class MulApp {
    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner sc = new Scanner(System.in);
        int num = 0;
        long mul = 1;
        int i = 1;

        // Data input
        System.out.println("Εισάγετε ένα ακέραιο για να υπολογιστεί το γινόμενο: ");
        num = sc.nextInt();

        // Process
        while (i <= num) {
            mul *= i;
            i++;

        }

        // Εκτύπωση αποτελέσματος
        System.out.printf("Το γινόμενο είναι: %,d\n", mul);
    }
}
