package gr.aueb.cf.ch3;

import java.sql.SQLOutput;
import java.util.Scanner;

/**
 * Ο χρήστης είσαγει το άθροισμα των βαθμών σε
 * κάποια μαθήματα καθώς και το πλήθος των μαθημάτων
 * και το πρόγραμμα υπολογίζει τον μέσο όρο και στη
 * συνέχεια με βάση τον μέσο όρο, δίνει στο χρήστη το
 * ακόλουθο feedback: 9-10 Άριστα, 7-8 Πολύ καλά,
 * 5-6 Καλά, <5 Αποτυχία
 *
 * Αν το άθροισμα των μαθημάτων είναι -1 έξοδος
 * <p>
 * Data Rules
 * Το άθροισμα των βαθμών δεν είναι αρνητικό
 * το πλήθος των μαθημάτων δεν μπορεί να είναι αρνητικό ή μηδέν
 * <p>
 * Rule (invariant)
 * Ο μέσος όρος πρέπει να είναι μεταξύ 0 - 10
 */
public class GradesApp {
    public static void main(String[] args) {
        int totalMarks = 0;
        int modulesCount = 0;
        int average = 0;

        Scanner in = new Scanner(System.in);

        while (true) {
            System.out.println("Εισάγετε το άθροισμα των βαθμών (-1 για έξοδο): ");
            totalMarks = in.nextInt();

            if (totalMarks == -1) {
                System.out.println("Επιλέξατε έξοδο...");
                break;
            }

            if (totalMarks < 0 ) {
                System.out.println("Παρακαλώ εισάγετε σωστές τιμές. Το άθροισμα των βαθμών πρέπει να είναι θετικός.");
                continue;
            }

            System.out.println("Εισάγετε το πλήθος των μαθημάτων");
            modulesCount = in.nextInt();

            if (modulesCount <= 0) {
                System.out.println("Παρακαλώ εισάγετε σωστές τιμές. Το σύνολο των μαθημάτων πρέπει να είναι θετικός.");
                continue;
            }

            average = totalMarks / modulesCount;

            if (average > 10) {
                System.out.println("Παρακαλώ εισάγετε σωστές τιμές. Ο μέσος όρος πρέπει να είναι μεταξύ 0 και 10.");
                continue;
            }
            if (average >= 9) {
                System.out.printf("Ο μέσος όρος είναι %d. Άριστα!\n", average);

            } else if (average >=7) {
                System.out.printf("Ο μέσος όρος είναι %d. Πολύ καλά!\n", average);
            } else if (average >= 5) {
                System.out.printf("Ο μέσος όρος είναι %d. Καλά!\n", average);
            } else {
                System.out.printf("Ο μέσος όρος είναι %d. Αποτυχία!\n", average);

            }
        }
    }
}
