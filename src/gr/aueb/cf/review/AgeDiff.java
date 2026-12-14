package gr.aueb.cf.review;

/**
 * Έστω ένας πίνακάς ακεραίων που περιέχει ηλικίες σε έτη.
 * Και έστω age είναι η ηλικία ενός ατόμου.
 *
 * Γράψτε μια μέθοδο που επιστρέφει την ηλικιακή διαφορά του ατόμου
 * απο τη μέγιστη ηλικία του πίνακα.
 */
public class AgeDiff {
    public static void main(String[] args) {
        int[] ages = {12, 34, 56, 78, 90};
        int age = 45;

        int diff = getAgeDiff(ages, age);
        System.out.printf("The age difference is: %d", diff);

    }
    /**
     * Υπολογίζει την ηλικιακή διαφορά του ατόμου απο τη μέγιστη ηλικία του πίνακα.
     *
     * @param ages ο πίνακας με τις ηλικίες
     * @param age η ηλικία του ατόμου
     * @return η ηλικιακή διαφορά
     */
    public static int getAgeDiff(int[] ages, int age) {
        if (ages == null || ages.length == 0) return 0;

        int maxAge = ages[0];
        for (int a : ages) {
            if (a > maxAge) {
                maxAge = a;
            }
        }
        return maxAge - age;
    }
}
