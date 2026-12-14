package gr.aueb.cf.ch3;

/**
 * Υπολογίζει το άθρισμα των ακεραίων
 * από το 1 έως το δέκα
 */
public class SumApp {
    public static void main(String[] args) {

        int i = 1;
        int sum = 0;

        while (i <= 10) {
            sum += i;
            i++;
        }
        System.out.println("Το άθροισμα ειναι " + sum);
    }
}
