package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 *  Υπολογίει το base^power. Ο χρήστης εισάγει
 *  το base και το power και το πρόγραμμα υπολογίζει
 *  το base^power και εκτυπώνει το αποτέλεσμα.
 */
public class PowerApp {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;
        int i = 1;

        System.out.println("Εισάγετε το base: ");
        base = in.nextInt();

        System.out.println("Εισάγετε το power: ");
        power = in.nextInt();


        while (i <= power) {
            result *= base;
            i++;
        }
        System.out.printf("Το αποτέλεσμα του %d στην %dη είναι: %d\n", base, power, result);
    }
}
