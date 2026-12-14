package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Υπολογίζει τη δύναμή του base^power με μέθοδο
 */
public class PowerApp {
    public static void main(String[] args) {
        int base = 0;
        int power = 0;
        int result = 0;

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the base:");
        base = input.nextInt();
        System.out.println("Enter the power:");
        power = input.nextInt();

        result = power(base, power);
        System.out.printf("%d^%d = %d\n", base, power, result);
    }
    /**
     * Calculate the power of base.
     *
     * @param b the number of base.
     * @param p the number of power.
     * @return the power of base.
     */
    public static int power(int b, int p) {
        int result = 1;

        for (int i = 1; i <= p; i++) {
            result *= b;
        }

        return  result;
    }
}