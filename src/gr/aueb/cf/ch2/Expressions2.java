package gr.aueb.cf.ch2;

/**
 * Demo on expression syntax.
 */
public class Expressions2 {
    public static void main(String[] args) {

        // Δήλωση και αρχικοποίηση μεταβλήτων.
        int num1 = 20;
        int num2 = 60;
        int num3 = 25;
        int result = 0;
        int times = 10;
        int counter = 0;
        int rightDigit = 0;
        int leftDigit = 0;

        // Επεξεργασία με expressions.
        result = (num1 + 20) * (num2 - 30);
        counter = times++;      //post-increment counter -> 10, times -> 11
        counter = ++times;      //pre-increment counter -> 11, times -> 11

        leftDigit = num3 / 10;      // Η διαίρεση ακεραίων δίνει ακέραιο, απαγορε΄θετε η διαίρεση με το 0
        rightDigit = num3 % 10;

        System.out.println("Result is " + result);
        System.out.println("Counter is " + counter);
        System.out.println("Left is " + leftDigit);
        System.out.println("Right is " + rightDigit);

    }
}
