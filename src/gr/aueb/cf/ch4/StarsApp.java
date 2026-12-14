package gr.aueb.cf.ch4;

public class StarsApp {
    public static void main(String[] args) {

        // Δέκα οριζόντια *
        for (int i = 1; i <=10; i++) {
            System.out.print("*");
        }

        // Κάθετα αστεράκια
        for (int i = 1; i <=10; i++) {
            System.out.println("*");
        }

        // 10 χ 10 αστεράκια
        for (int i = 1; i <=10; i++) {

            for (int j = 1; j <=10; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 1η γραμμή 1, 2η γραμμή 2, 3η γραμμή 3, …. 10η γραμμή 10 αστεράκια
        for (int i = 1; i <=10; i++) {

            for (int j = 1; j <=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 1η γραμμή 10, 2η γραμμή 9, 3η γραμμή 8, …. 10η γραμμή 1 αστεράκι
        for (int i = 1; i <=10; i++) {
            for (int j = i; j <= 10; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
