package gr.aueb.cf.ch8;

/**
 * Χειρίζεται το NullPointerException.
 */
public class NpeApp {
    public static void main(String[] args) {
        String s = null;

        s = getHelloOrNull();

        if (s == null) {
            System.out.println("Η μεταβλητή s είναι null.");
            return;
        } else {
            System.out.println(s.length());
        }

    }

    public static String getHelloOrNull() {
        return null;
    }
}
