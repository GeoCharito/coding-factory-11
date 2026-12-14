package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Το πρόγραμμα ζητάει από τον χρήστη να εισάγει δύο ακέραιους αριθμούς
 * και στη συνέχεια εκτελεί τη διαίρεση του πρώτου αριθμού με το δεύτερο.
 * Αν ο δεύτερος αριθμός είναι μηδέν, τότε αποτυγχάνει η διαίρεσή και
 * δημιουργήστε ενα {@link ArithmeticException} κατά την εκτέλεση του προγράμματος
 * χωρίς να το χειριστούμε.
 */
public class Arithmetic1App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Εισάγετε δύο ακέραιους αριθμούς:");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        result = num1 / num2;       // αν num2 είναι 0, θα δημιουργηθεί ArithmeticException

        System.out.println("Το αποτέλεσμα της διαίρεσης είναι: " + result);
    }
}
