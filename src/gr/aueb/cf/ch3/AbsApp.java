package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο
 * και το πρόγραμμα υπολογίζει το απόλυτο του ακεραίου.
 * Το απόλυτο ενός ακεραίου είναι πάντα θετικός
 *
 * Για παράδειγμα το απόλυτο του -5 είναι 5, ενώ
 * του 5 είναι 5
 */
public class AbsApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        int abs = 0;

        System.out.println("Δώστε ένα αριθμό: ");
        num = sc.nextInt();

        abs = (num >= 0) ? num : -num;

        System.out.printf("Η απόλυτη τιμή του %d είναι %d", num, abs);


    }
}
