package gr.aueb.cf.ch4;

import java.util.Scanner;

public class Testapp {
    public static void main(String[] args) {
        int numStars = 0;
        char chStar = '*';

        Scanner sc = new Scanner(System.in);

        numStars =  sc.nextInt();

        for (int i = numStars; i > 0; i--) {
            System.out.print(" " + chStar);
        }

    }
}
