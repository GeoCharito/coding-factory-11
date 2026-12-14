package gr.aueb.cf.ch7;

/**
 * Παλινδρομική (ή καρκινική) λέξη είναι μια λέξη που διαβάζεται το ίδιο και απο το τέλος
 * Για παράδειγμά, οι λέξεις "level",
 */
public class Palindrome {
    public static void main(String[] args) {

    }
    public static boolean isPalindrome(String str) {

        for (int i = 0, j = str.length() - 1; i < j; i++, j--) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
        }
        return true;
    }
    public static boolean isPalindromeV2(String str) {

        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);

        // return new StringBuilder(str).reverse().toString().equals(reversed);

    }
}
