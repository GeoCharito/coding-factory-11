package gr.aueb.cf.ch7;

/**
 * Επιστρέφει την πρώτη θση εμφάνισής ενός
 */
public class StrindexOf {
    public static void main(String[] args) {
        String s = "Coding Factory";

        int positionOding = s.indexOf("o");
        System.out.println("The index of 'o' is: " + positionOding);

        int positionOfLasto = s.lastIndexOf("o");
        System.out.println("The last index of 'o' is: " + positionOfLasto);

        String filename = "hello.txt";
        String extension = filename.substring(filename.lastIndexOf(".") + 1);
        System.out.println("The extension of the file is: " + extension);
        String filenameWithoutExtension = filename.substring(0, filename.lastIndexOf("."));
        System.out.println("The filename is: " + filenameWithoutExtension);

        // charAt
        char ch = s.charAt(0);
        System.out.println("The first character is: " + ch);
    }
}
