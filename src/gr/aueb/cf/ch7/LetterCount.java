package gr.aueb.cf.ch7;

/**
 * Δημιουργήστε μια μέθοδο που να παίρνει ως είσοδο
 * ενα String και ενα char και να επιστρέφει το πλήθος
 * των εμφανίσεων του char mesa sto String.
 * <p>
 * s[2] -> s.charAt(2)
 */
public class LetterCount {
    public static void main(String[] args) {
        String s1 = "Coding Factory";
        char c1 = 'o';
        System.out.println(getLetterCount(s1, c1));

    }

    /**
     * Calculate the number of occurrences of a letter in a string.
     *
     * @param s      the string to search
     * @param letter the letter to count
     * @return the number of occurrences of the letter in the string.
     */
    public static int getLetterCount(String s, char letter) {
        if (s == null) return -1;

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == letter) {
                count++;
            }
        }
        return count;
    }
}
