package gr.aueb.cf.ch8;

import java.util.Scanner;

/**
 * Το {@link java.util.InputMismatchException} δημιουργείται όταν η είσοδος
 * δεν ταιριάζει με τον αναμενόμενο τύπο. Για παράδειγμα, αν ζητήσουμε από
 * τον χρήστη να εισάγει έναν ακέραιο αριθμό
 * και ο χρήστης εισάγει ένα String που δεν είναι ακέραιος.
 */
public class InputExceptionApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;

        System.out.println("Εισάγετε έναν ακέραιο αριθμό:");

        if (!sc.hasNextInt()) {      // state check στον Scanner
            System.out.println("Σφάλμα: Δεν εισάγατε έναν ακέραιο αριθμό.");
            return;     // Τερματίζουμε το πρόγραμμα αν η είσοδος δεν είναι έγκυρη
        }

        num = sc.nextInt();

        System.out.println("Ο αριθμός που εισάγατε είναι: " + num);
    }
}
