package gr.aueb.cf.ch3;


import java.util.Scanner;

/**
 * Ο χρήστης εισάγει την τιμή ενός προϊόντος
 * και το ποσοστό έκπτωσης
 * Το πρόγραμμα υπολογίζει την τελική τιμή
 * ---------------------------------------
 * Rules:
 * Η τιμή θα πρέπει >0
 * Η τιμή == 0 -> έξοδος από το πρόγραμμα
 * Η έκπτωση θα πρέπει >= 0 και <= 100
 */
public class DiscountApp {

    public static void main(String[] args) {

        // Declares
        Scanner sc = new Scanner(System.in);
        int price = 0;
        int discount = 0;
        int finalPrice = 0;

        // Data Input
        // Data Validation
        while (true) {
            System.out.println("Εισάγετε τη τιμή προϊόντος (Έξοδος με 0):");
            price = sc.nextInt();

            if ( price == 0){
                System.out.println("Έξοδος από το πρόγραμμα");
                break;
            }

            if (price < 0) {
                System.out.println("Μη αποδεκτή τιμή προϊόντος!");
                continue;
            }

            while (true) {
                System.out.println("Εισάγετε έκπτωση (0-100):");
                discount = sc.nextInt();

                if (discount < 0 || discount > 100) {
                    System.out.println("Η έκπτωση πρέπει να είναι μεταξύ 0-100");
                    continue;
                }

                break;
            }

            //Data Process

            finalPrice = price *  (100  - discount) / 100;

            System.out.printf("Η τελική τιμή του προϊόντος = %d", finalPrice);
            break;
        }
    }
}
