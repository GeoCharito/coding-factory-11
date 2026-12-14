package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 *  Υλοποιεί ένα μενού με επιλογές
 *  και πολλαπλά if - else if -else
 */
public class MultipleIfApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while(true) {
            System.out.println("Επιλέξτε μία από τις παρακάτω επιλογές:\n");
            System.out.println("1. Προβολή προφίλ");
            System.out.println("2. Επεξεργασία προφίλ");
            System.out.println("3. Ρυθμίσεις...");
            System.out.println("4. Βοήθεια");
            System.out.println("5. Έξοδος");

            choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("Επιλέξατε έξοδο.\n");
                break;
            }
            if (choice <1 || choice > 5) {
                System.out.println("Μη έγκυρη τιμή\n");
                continue;
            }
            if (choice == 1) {
                System.out.println("Επιλέξατε Προβολή προφίλ.\n");
            } else if (choice == 2) {
                System.out.println("Επιλέξατε Επεξεργασία προφίλ.\n");
            } else if (choice == 3) {
                System.out.println("Επιλέξατε Ρυθμίσεις....\n");
            } else  {
                System.out.println("Επιλέξατε Βοήθεια.\n");
            }
        }
    }
}
