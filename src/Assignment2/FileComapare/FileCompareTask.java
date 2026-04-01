package Assignment2.FileComapare;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;

public class FileCompareTask implements Runnable {

    private final String input;
    private final PrintWriter out;

    public FileCompareTask(String input, PrintWriter out) {
        this.input = input;
        this.out = out;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + ": Processing " + input);

        String result = processCommand(input);

        System.out.println(threadName + ": " + result);
        out.println(result);
    }

    private String processCommand(String input) {

        String[] parts = input.split("\\s+");

        // Expected: compare file1 file2
        if (parts.length != 3 || !parts[0].equalsIgnoreCase("COMPARE")) {
            return "ERROR: Usage -> COMPARE <file1> <file2>";
        }

        String file1 = parts[1];
        String file2 = parts[2];

        File f1 = new File(file1);
        File f2 = new File(file2);

        if (!f1.exists() || !f2.exists()) {
            return "ERROR: File not found";
        }

        if (!f1.isFile() || !f2.isFile()) {
            return "ERROR: Must be regular files";
        }

        try {
            byte[] b1 = Files.readAllBytes(f1.toPath());
            byte[] b2 = Files.readAllBytes(f2.toPath());

            if (b1.length != b2.length) {
                return "DIFFERENT";
            }

            for (int i = 0; i < b1.length; i++) {
                if (b1[i] != b2[i]) {
                    return "DIFFERENT";
                }
            }

            return "IDENTICAL";

        } catch (IOException e) {
            return "ERROR: " + e.getMessage();
        }
    }
}
