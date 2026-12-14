package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 *  Ο χρήστης είσαγει ένα ακέραιο αριθμό
 *  έστω n και το πρόγραμμα υπολογίζει το άθροισμα
 *  1 + 2 + ... + n
 */
public class SumApp2 {
    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταβλητών
        Scanner in = new Scanner(System.in);
        int num = 0;
        int sum = 0;
        int i = 1;

        // Data input
        System.out.println("Εισάγετε ένα ακέραιο αριθμό για να υπολογιστεί το άθροισμα: ");
        num = in.nextInt();

        while (i <= num) {
            sum += i;
            i++;
        }
        System.out.println("Το άθροισμα είναι: " + sum);
    }
}
