package Assignment1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.stream.Stream;

public class FileInspector {

    public static void main ( String[] args ) {
        if(args.length < 2){
            printUsage();
        }

        String command = args[0];

        try {

            switch (command){
                case "info":
                    showInfo(args[1]);
                    break;
                case "list":
                    listDirectories(args[1]);
                    break;
                case "find":
                    if (args.length < 3) {
                        System.out.println("Error: find requires <directory> <filename>");
                        return;
                    }
                    findFile(args[1], args[2]);
                    break;
                default:
                    printUsage();

            }

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    private static void showInfo(String pathStr) throws IOException{

        Path path = Paths.get(pathStr);

        if (!Files.exists(path)) {
            System.out.println("Path does not exist.");
            return;
        }

        BasicFileAttributes attr = Files.readAttributes(path,BasicFileAttributes.class);

        System.out.println("Name: " + path.getFileName());
        System.out.println("Path: " + path.toAbsolutePath());

        if(attr.isDirectory()){
            System.out.println("Type: Directory");
            System.out.println("Size: " + getDirectorySize(path) + "bytes");
        }else if(attr.isRegularFile()){
            System.out.println("Type: Regular file");
            System.out.println("Size: " + attr.size() + "bytes");
        }else{
            System.out.println("Other type");
        }

        SimpleDateFormat sdf =  new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formatted = sdf.format(attr.lastModifiedTime().toMillis());

        System.out.println("Last modified: " + formatted);
    }

    public static long getDirectorySize(Path dir) throws IOException{
        long totalSize = 0;

        try(Stream<Path> paths = Files.walk(dir)) {
            for(Path p: (Iterable<Path>) paths :: iterator){
                if(Files.isRegularFile(p)){
                    totalSize += Files.size(p);
                }
            }
        }
        return totalSize;
    }

    public static void listDirectories(String directory) throws IOException{
        Path start = Paths.get(directory);

        if(!Files.exists(start)){
            System.out.println("Directory does not exist.");
        }

        try (Stream<Path> paths = Files.walk(start)){
            for(Path p : (Iterable<? extends Path>) paths :: iterator){

                String type = Files.isDirectory(p) ? "Directory" : "File";
                long size = Files.isDirectory(p) ? 0 : Files.size(p);

                System.out.println(p.getFileName() +
                        "|" + type + "| " + size + "bytes");
            }
        }
    }

    public static void findFile(String directory, String file) throws IOException{

        Path start = Paths.get(directory);

        if (!Files.exists(start)) {
            System.out.println("Directory does not exist.");
            return;
        }

        boolean found = false;

        try (Stream<Path> paths  = Files.walk(start)){
            for(Path p : (Iterable<? extends Path>) paths :: iterator){

                if(p.getFileName().toString().equals(file)){
                    System.out.println("Found: " + p.toAbsolutePath());
                    found = true;
                }
            }
        }

        if(!found){
            System.out.println("File not found");
        }
    }


    public static void printUsage(){
        System.out.println("Usage:");
        System.out.println(" java FileInspector info <path>");
        System.out.println(" java FileInspector list <directory>");
        System.out.println(" java FileInspector find <directory> <filename>");
    }
}
