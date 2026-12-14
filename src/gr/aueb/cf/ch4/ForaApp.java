package gr.aueb.cf.ch4;

/**
 * Εκτυπώνει κάθε iteration number μέσα
 * σε μία for.
 */
public class ForaApp {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++){
            System.out.println(i + " ");
        }
        System.out.println();

        for (int j = 10; j >= 1; j--){
            System.out.println(j + " ");
        }
    }
}
