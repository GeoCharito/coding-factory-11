package gr.aueb.cf.ch9;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * Demonstrates the usage of java.io package for writing to files.
 */
public class FileWritersJavaIo {
    public static void main(String[] args) {
        File file = new File("C:/tmp/test.txt");
        try {
            fileWriter(file);
            bufferedWriter(file);
            printWriter(file);
            printStream(file);
        } catch (IOException e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }

    public static void fileWriter(File file) throws IOException {
        try (FileWriter fw = new FileWriter(file, StandardCharsets.UTF_8, true)) {
            fw.write("Hello, World!\n");
            fw.flush();

        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }

    public static void bufferedWriter(File file) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, StandardCharsets.UTF_8, true))) {
            bw.write("Hello, Buffered World!\n");
            bw.flush();

        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
            throw e;
        }
    }

    public static void printWriter(File file) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file, StandardCharsets.UTF_8, true))) {
            pw.println("Hello, Print World!");
            pw.flush();

        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
            throw e;
        }
    }

    public static void printStream(File file) throws IOException {
        try (PrintStream ps = new PrintStream(file, StandardCharsets.UTF_8)) {
            ps.println("Hello, Print Stream World!");
            ps.flush();

        } catch (IOException e) {
            System.err.println("An error occurred while writing to the file: " + e.getMessage());
            throw e;
        }
    }
}
