package Assignment1;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class FileStats {
    public static void main ( String[] args ) {
        if(args.length < 2){
            printUsage();
            return;
        }

        String command = args[0];

        try{
            switch (command){

                case "stats":
                showStats(args[1]);
                break;
                case "count":
                    if(args.length < 3){
                        System.out.println("Error: count requires <directory> <extension>");
                    }
                    countFiles(args[1], args[2]);
                    break;
                case "largest":
                    findLargest(args[1]);
                    break;
                default:
                    printUsage();
            }

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    private static void showStats(String directory) throws IOException{
        Path start = Paths.get(directory);

        if(!Files.exists(start)){
            System.out.println("Directory does not exits.");
        }

        long fileCount = 0;
        long dirCount = 0;
        long totalSize = 0;

        try (Stream<Path> paths = Files.walk(start)){
            for(Path p : (Iterable<? extends Path>) paths :: iterator){

                if (Files.isDirectory(p)){
                    dirCount++;
                }else{
                    fileCount++;
                    totalSize += Files.size(p);
                }
            }
        }

        System.out.println("Total files: " + fileCount);
        System.out.println("Total directories: " + dirCount);
        System.out.println("Total size: " + totalSize + "bytes");

    }

    private static void countFiles(String directory, String extension) throws IOException{

        Path start = Paths.get(directory);

        if(!Files.exists(start)){
            System.out.println("Directory does not exist");
        }

        long count = 0;

        try(Stream<Path> pathStream = Files.walk(start)){
            for(Path p: (Iterable<? extends Path>) pathStream :: iterator){

                if(Files.isRegularFile(p) && p.getFileName().toString().endsWith("." + extension)){
                    count++;
                }
            }
        }

        System.out.println("Number of ." + extension + "files: " + count);
    }

    private static void findLargest(String directory) throws IOException{

        Path start = Paths.get(directory);

        if(!Files.exists(start)){
            System.out.println("Directory does not exist.");
        }

        Path largestFile = null;
        long maxSize = -1;

        try (Stream<Path> paths = Files.walk(start)){
            for(Path p: (Iterable<? extends Path>) paths :: iterator){

                if(Files.isRegularFile(p)){
                    long size = Files.size(p);

                    if(size > maxSize){
                        maxSize = size;
                        largestFile = p;
                    }
                }
            }
        }

        if(largestFile != null){
            System.out.println("Largest file: " + largestFile.getFileName() + "(" + maxSize + "bytes)");
        }else {
            System.out.println("No files found.");
        }
    }

    public static void printUsage(){
        System.out.println("Usage:");
        System.out.println(" java FileStats stats <directory>");
        System.out.println(" java FileStats count <directory> <extension>");
        System.out.println(" java FileStats largest <directory>");
    }
}
