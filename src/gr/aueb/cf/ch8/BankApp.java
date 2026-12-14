package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Η {@link BankApp} είναι παρέχει μια μο υπηρεσία,
 * την υπηρεσία κατάθεσης.
 */
public class BankApp {
    static double balance = 0.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = 0.0;

        try {
            System.out.println("Εισάγετε το ποσό κατάθεσης:");
            amount = sc.nextDouble();

            deposit(amount);

            System.out.println("Η καταθέση ολοκληρώθηκε. Το νέο υπόλοιπο είναι: " + balance);
        } catch (Exception e) {
            System.out.println("Η κατάθεση απέτυχε.");
        }

    }

    /**
     * Καταθέτει ένα ποσό στον λογαριασμό.
     *
     * @param amount Το ποσό που θα κατατεθεί. Πρέπει να είναι θετικός αριθμός.
     * @throws Exception Αν το ποσό είναι αρνητικό, δημιουργείται μια εξαίρεση με κατάλληλο μήνυμα.
     */
    public static void deposit(double amount) throws Exception {    //checked exception
        try {
            if (amount < 0)
                throw new Exception("Το ποσό κατάθεσης πρέπει να είναι θετικό.");   // custom exception message
            balance += amount;  // balance = balance + amount
        } catch (Exception e) {
            System.err.println("Σφάλμα: " + e.getMessage());    //logging
            throw e;                                            //rethrow για να ενημερωθεί ο caller
        }

    }
}
