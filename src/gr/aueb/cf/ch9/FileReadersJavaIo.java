package gr.aueb.cf.ch9;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Demonstrates the usage of java.io.package.
 */
public class FileReadersJavaIo {
    public static void main(String[] args) {
        File file = new File("C:/tmp/test.txt");
        try{
            fileReader(file);
            bufferedReader(file);
            scannerReader(file);
    } catch (IOException e) {
        System.err.println("An error occurred: " + e.getMessage());
    }
    }
    public static void fileReader(File file) throws IOException {
        try (FileReader fr = new FileReader(file, StandardCharsets.UTF_8)) {
            int ord = 0;

            while ((ord = fr.read()) != -1) {
                System.out.print((char) ord);
            }

        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
            throw e;
        }
    }
    public static void bufferedReader(File file) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("An error occurred while reading the file: " + e.getMessage());
            throw e;
        }
    }
    public static void scannerReader(File file) throws IOException {
        try (Scanner sc = new Scanner(file, StandardCharsets.UTF_8)) {

            while (sc.hasNext()) {

                String token = sc.next();
                System.out.print(token);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
            throw e;
        }
    }
}
