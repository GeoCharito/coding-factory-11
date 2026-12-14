package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης να εισάγει ενα ποσό για ανάληψή (πολλαπλάσιο του 20)
 * και το πρόγραμμά να αφαιρεί το ποσό απο το υπόλοιπο του λογαριασμού
 * ελέγχοντας 1) όταν το ποσό Είναι 0 Αυτό σημαίνει έξοδος, 2) όταν το ποσό
 * είναι αρνητικό δεν επιτρέπεται ανάληψή, και 3) όταν το ποσό δεν είναι
 * πολλαπλάσιο του 20 δεν επιτρέπεται ανάληψή, 4) Όταν το ποσό υπερβαίνει
 * το υπόλοιπο δεν επιτρέπεται ανάληψή.
 */
public class AtmWithdrawal {
    public static void main(String[] args) {
        final int EXIT = 0;
        final int EURO20 = 20;
        Scanner sc = new Scanner(System.in);
        int balance = 500;
        int amount = 0;

        while(true) {
            System.out.printf("Εισάγετε ποσό ανάληψής (πολλαπλάσιο του %d, %d για έξοδο.\n", EURO20, EXIT);
            amount = sc.nextInt();

            if (amount == EXIT) {
                System.out.println("Επιλέξατε έξοδο...");
                break;
            }
            if (amount < 0) {
                System.out.println("Το ποσό πρέπει να είναι θετικό.");
                continue;
            }
            if (amount % EURO20 != 0) {
                System.out.println("Το ποσό πρέπει να είναι πολλαπλάσιο του 20.");
                continue;
            }
            if (amount > balance) {
                System.out.println("Ανεπαρκές υπόλοιπο.");
                continue;
            }
            balance -= amount;
            System.out.printf("Ανάληψή %d ευρώ (%d χαρτονομίσματά των %d)\n", amount, amount / EURO20,EURO20);
        }
        System.out.printf("\nΤο υπόλοιπο είναι %d \u20AC",balance);
    }
}
