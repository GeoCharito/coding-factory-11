package gr.aueb.cf.ch2;

import java.util.Scanner;

/**
 * Ο χρήστης εισάγει έναν ακέραιο που αντιστοιχεί
 * σε ώρες (hours). Το πρόγραμμα μετατρέπει σε λεπτά
 * (minutes) και δευτερόλεπτα (seconds) και τα εκτυπώνει.
 */
public class HoursToMinSec {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        // Δήλωση και αρχηκοποίηση μεταβλητών
        int hours = 0;
        int minutes = 0;
        int seconds = 0;
        final int MINUTE_PER_HOUR = 60;
        final int SECOND_PER_MINUTE = 3600;

        // Input
        System.out.println("Εισάγεται ώρες: ");
        hours = in.nextInt();

        // Process
        minutes = hours * MINUTE_PER_HOUR;
        seconds = hours * SECOND_PER_MINUTE;

        // Εκτυπώνει τις ώρες σε λεπτά και σε δευτερόλεπτα
        System.out.printf("Οι %d ώρες ειναι %d σε λεπτά και %d σε δευτερόλεπτα ", hours, minutes, seconds);

    }
}
