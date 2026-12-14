package gr.aueb.cf.ch7;

/**
 * Strings equals and compare operations
 */
public class StrEqualsAndCompare {
    public static void main(String[] args) {
        String s1 = "Coding Factory";
        String s2 = "Coding Factory";
        System.out.println(s1 == s2);       // ισότητά δεικτών
        System.out.println(s1.equals(s2));  // ισότητά περιεχομένων

        String s3 = new String("Coding Factory");
        System.out.println(s1 == s3);       // false
        System.out.println(s1.equals(s3));  //true

        System.out.println(s1.equalsIgnoreCase(s2));    //true

        // CompareTo() method

        if (s1.compareTo(s2) > 0) {
            System.out.println("s1 > s2");
        } else if (s1.compareTo(s2) < 0) {
            System.out.println("s1 < s2");
        } else { // if (s1.compareTo(s2) == 0)
            System.out.println("s1 == s2");
        }
    }
}
