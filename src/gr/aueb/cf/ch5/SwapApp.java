package gr.aueb.cf.ch5;

/**
 * Ορίζει μια μεθοδο void swap(int a, int b) η
 * οποια έχει στόχο να ανταλλάξει αμοιβαία τις τιμές
 * των α, β. Δηλαδή a -> b και το b -> a.
 */
public class SwapApp {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.printf("Πριν το swap a = %d, b = %d\n", a, b);

        swap(a, b);

        System.out.printf("Μέτα το swap a = %d, b = %d\n", a, b);

    }

    /**
     * Swaps the values of a and b.
     *
     * @param a the first int to swap.
     * @param b the second int to swap
     */
    public static void swap(int a, int b) {
        int tmp = a;
        a = b;
        b = tmp;
        System.out.println("a = " + a + " b = " + b);
    }
}
