package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Υπολογίζει το παραγοντικό του n! = 1 * 2 * 3 * .. n
 * όπου το n είναι ακέραιος και το εισάγει ο χρήστης
 *
 * Παράδηγμα 5! = 1 * 2 * 3 * 4 * 5 = 120
 */
public class FactorialApp {

    public static void main(String[] args) {
        Scanner in =  new Scanner(System.in);
        int num = 0;
        int factorial = 1;
        int i = 1;

        System.out.println("Εισάγετε το παραγοντικό: ");
        num = in.nextInt();

        while (i <= num) {
            factorial *= i;
            i++;
        }
        System.out.printf("Το παραγοντικό του %d είναι %d\n", num, factorial);
    }
}
