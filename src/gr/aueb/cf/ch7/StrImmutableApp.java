package gr.aueb.cf.ch7;

/**
 * s1 θα δείξει σε νεα θέση στο heap, ενω το
 * παλιό string μένει χωρίς αναφορά (reference) και θα
 * διαγράφει απο τον garbage collector.
 * <p>
 * Επόμενος, τα strings είναι immutable (αμετάβλητα)
 */
public class StrImmutableApp {
    public static void main(String[] args) {
        String s1 = "Coding Factory";
        s1 = "Coding Plus";
    }
}
