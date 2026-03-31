package Assignment2.PrimeServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class PrimeServer {
    public static void main ( String[] args ) {
        try (ServerSocket server = new ServerSocket(8000)){
            System.out.println("Server started on port 8000");

            while (true){
                Socket client = server.accept();
                System.out.println("Client connected");

                new Thread(new Worker(client)).start();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

class Worker implements Runnable{
    private Socket client;

    public Worker(Socket client){
        this.client = client;
    }


    @Override
    public void run () {
        try(BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);
            ){

            String input = in.readLine();

            try {
                int number = Integer.parseInt(input);
                String threadName = Thread.currentThread().getName();

                System.out.println(threadName + ": Checking " + number);

                String result = checkPrime(number);

                System.out.println(threadName + ": " + result);

                out.println(result);
            }catch (NumberFormatException e){
                out.println("Invalid input");
            }

            client.close();
            System.out.println("Client disconnected");

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    private String checkPrime(int n){
        if(n <= 1) return "Not prime";

        for (int i = 2; i <= Math.sqrt(n) ; i++) {
            if(n % 1 == 0){
                return "NOT Prime (divisible by " + i + ")";
            }
        }
        return "PRIME";
    }
}
