package Assignment1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.stream.Stream;

public class FileSearch {
    public static void main ( String[] args ){
        if(args.length == 0){
            System.out.println("No command provided");
            return;
        }

        String command = args[0];

        try {
            switch (command){

                case "search":
                    if(args.length < 3){
                        System.out.println("Error");
                    }
                    searchFile(args[1], args[2]);
                    break;

                case "list":
                    listDirectory(args[1]);
                    break;
                case "hash":
                    hashFile(args[1]);
                    break;
                default:
                    printUsage();
            }
        }catch (IOException e){
            e.printStackTrace();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    private static void searchFile(String directory, String filename) throws IOException{
        Path start = Paths.get(directory);

        if(!Files.exists(start)){
            System.out.println("Directory does not exist");
            return;
        }

        boolean found = false;

        try (Stream<Path> paths = Files.walk(start)){
            for(Path p: (Iterable<? extends Path>) paths:: iterator){
                if(p.getFileName().toString().equals(filename)){
                    System.out.println("Found: " + p.toAbsolutePath());
                    found = true;
                }
            }
        }
        if(!found){
            System.out.println("File not found");
        }
    }

    private static void listDirectory(String directory) throws IOException{
        Path start = Paths.get(directory);

        if(!Files.exists(start)){
            System.out.println("Directory does not exist.");
        }

        try (Stream<Path> pathStream = Files.walk(start)){
            for(Path p: (Iterable<? extends Path>) pathStream :: iterator){

                String type = Files.isDirectory(p) ? "Directory" : "File";
                long size = Files.isDirectory(p) ? 0 : Files.size(p);

                System.out.println(p.getFileName() + " | " + type + " | " + size + " bytes");
            }
        }
    }

    private static void hashFile(String file) throws Exception{
        Path path  = Paths.get(file);

        if(!Files.exists(path) || Files.isDirectory(path)){
            System.out.println("Invaild file");
        }

        byte[] fileBytes = Files.readAllBytes(path);

        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(fileBytes);

        System.out.println("SHA-256 Hash: " + bytesToHex(hashBytes));
    }

    private static String bytesToHex(byte[] bytes){
        StringBuilder hex = new StringBuilder();

        for (byte b: bytes){
            hex.append(String.format("%02x", b));
        }

        return hex.toString();
    }

    private static void printUsage(){
        System.out.println("Usage:");
        System.out.println(" java FileSearch search <directory> <filename>");
        System.out.println(" java FileSearch list <directory>");
        System.out.println(" java FileSearch hash <file>");
    }
}
