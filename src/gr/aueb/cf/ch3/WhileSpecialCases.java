package gr.aueb.cf.ch3;

/**
 *  Special case of while
 *  1. Zero iterations
 *  2. One iteration
 *  3. Eternal iteration
 */
public class WhileSpecialCases {
    public static void main(String[] args) {
        int i = 1;

        // Zero
        while (i <= 0) {
            System.out.println("Δεν μπαίνει στη while");
            i++;
        }
        // One
        while (i <= 1) {
            System.out.println("Μόνο μία φορά");
        }

        // Eternal
        while (true){
            System.out.println("Ατέρμονο loop");
        }
    }
}
