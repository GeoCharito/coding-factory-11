package gr.aueb.cf.ch5;

import java.util.Scanner;

/**
 * Ορίζει τις μεθόδους isEven και isOdd για τον
 * έλεγχο ενός ακεραίου αν Είναι άρτιος ή περιττός.
 */
public class EvenOrOddApp {
    public static void main(String[] args) {
        int a = 0;
        boolean isEven = false;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        a  = sc.nextInt();

        isEven = isEven(a);

        System.out.println(isEven);


    }

    /**
     * Calculate if an int is even or not
     *
     * @param a the int to evaluate.
     * @return true if the param is even, false otherwise.
     */
    public static boolean isEven(int a){
        return a % 2 == 0;
    }
    public static boolean isOdd(int a){
        return !isEven(a);
    }
}
