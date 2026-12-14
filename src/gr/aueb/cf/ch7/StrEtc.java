package gr.aueb.cf.ch7;

/**
 * Διάφορές λειτουργίες με Strings
 */
public class StrEtc {
    public static void main(String[] args) {

        //Split a string into an array of strings
        String s = "Athens Uni Of Eco and Business";
        String[] lexemes;

        lexemes = s.split(" ");     // patterns

        for (String lexeme : lexemes) {
            System.out.println(lexeme);
        }

        // Concatenate strings
        String s1 = "Coding";
        String s2 = "Factory";
        String s3 = s1 + s2;
        String s4 = s1.concat(s2);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

        // Replace
        String s5 = s.replace(" ", "_");
        String s6 = s5.replaceAll(" +", "_");
        System.out.println(s);
        System.out.println(s5);
        System.out.println(s6);

        // Format
        char row = 'A';
        int col = 12;
        String seat = String.format("%c%d", row, col);
        System.out.println(seat);

        // Trim
        String s7 = "   Coding Factory   ";
        String s8 = s7.trim();
        System.out.println(s7);
        System.out.println(s8);

        // To Upper/Lower Case
        String s9 = "Coding Factory";
        String s10 = "coding factory";

        // Normalize
        boolean areEqualIgnoringCase = s9.toUpperCase().equals(s10.toUpperCase()); //equalsIgnoreCase
    }
}
