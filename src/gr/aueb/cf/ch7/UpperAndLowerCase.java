package gr.aueb.cf.ch7;

/**
 * Δοθέντος ενός string, μετατρέπει σε κεφάλαιά - πεζά εναλλάξ.
 * Παράδειγμά: "Coding Factory" -> "CoDiNg FaCtOrY"
 *
 * Character wrapper class -> Character.isLetter()
 */
public class UpperAndLowerCase {
    public static void main(String[] args) {
        String s = "Coding Factory";
        System.out.println(getUpperAndLowerCases(s));


    }
    public static String getUpperAndLowerCases (String inputStr) {
        char ch;
        int letterIndex = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < inputStr.length(); i++) {
            ch =  inputStr.charAt(i);
            if (Character.isLetter(ch)) {
                ch = letterIndex % 2 == 0
                        ? Character.toUpperCase(ch)
                        : Character.toLowerCase(ch);
                letterIndex++;
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}
