package gr.aueb.cf.ch2;

public class IntPrint {
   public static void main(String[] args) {
       int num = 10;
       int num2 = 20;

       System.out.print(num);
       System.out.println(num);
       System.out.printf("%d", num);

       System.out.println("Η τιμή του num ειναι: " + num);
       System.out.printf("Η τιμή του num ειναι: %d\n", num);

       System.out.println("Η τιμή του num ειναι: " + num + "και του num2 ειναι: " + num2);
       System.out.printf("Η τιμή του num ειναι: %d και του num2 ειναι: %d\n", num, num2);

    }
}
