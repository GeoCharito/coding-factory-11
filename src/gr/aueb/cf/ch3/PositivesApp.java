package gr.aueb.cf.ch3;

import java.util.Scanner;

public class PositivesApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = 0;
        int positiveCount = 0;

//        System.out.println(" Εισάγετε ένα ακέραιο (αρνητικός για έξοδο: ");
//        num = sc.nextInt();
//
//        while (num >= 0) {
//            positiveCount++;
//            System.out.println(" Εισάγετε ένα ακέραιο (αρνητικός για έξοδο: ");
//            num = sc.nextInt();

        while (true) {
            System.out.println(" Εισάγετε ένα ακέραιο (αρνητικός για έξοδο: ");
            num = sc.nextInt();
            if (num < 0) {

                break;
            }
            positiveCount++;
        }

        System.out.println("Οι αριθμός των θετικών αριθμών είναι: " + positiveCount);
    }
}
