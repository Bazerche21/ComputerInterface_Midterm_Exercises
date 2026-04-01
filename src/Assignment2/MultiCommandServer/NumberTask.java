package Assignment2.MultiCommandServer;

import java.io.PrintWriter;

public class NumberTask implements Runnable {

    private final String input;
    private final PrintWriter out;

    public NumberTask(String input, PrintWriter out) {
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

        if (parts.length != 2) {
            return "ERROR: Invalid command format";
        }

        String command = parts[0].toUpperCase();

        int number;
        try {
            number = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            return "ERROR: Invalid number";
        }

        switch (command) {
            case "PRIME":
                return checkPrime(number);

            case "EVEN":
                return (number % 2 == 0) ? "EVEN" : "ODD";

            case "FACT":
                return "Result: " + factorial(number);

            default:
                return "ERROR: Unknown command";
        }
    }

    private String checkPrime(int n) {
        if (n <= 1) return "NOT PRIME";

        if (n == 2) return "PRIME";

        if (n % 2 == 0) return "NOT PRIME";

        for (int i = 3; (long) i * i <= n; i += 2) {
            if (n % i == 0) {
                return "NOT PRIME (divisible by " + i + ")";
            }
        }

        return "PRIME";
    }

    private long factorial(int n) {
        if (n < 0) return -1;

        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}
