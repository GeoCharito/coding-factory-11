package gr.aueb.cf.ch7;

import java.util.Scanner;

/**
 * String Input/Output operations
 */
public class StrIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = "";
        String str2 = "";

        str1 = sc.next();       // reads until the first whitespace (whitespace, tab, newline)
        str2 = sc.nextLine();   // read until the first newline
    }
}
