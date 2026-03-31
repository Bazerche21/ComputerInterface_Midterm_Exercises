package Assignment1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.Arrays;

public class FileProps {
    public static void main ( String[] args ) {
        BufferedReader reader =
                new BufferedReader(new InputStreamReader(System.in));

        try {
            System.out.println("Enter command (props/dns/compare): ");
            String command = reader.readLine();

            if(command.equals("props")){
                System.out.println("Enter filename: ");
                String filename = reader.readLine();

                Path path = Paths.get(filename);

                if(!Files.exists(path)){
                    System.out.println("File does not exist.");
                    return;
                }

                BasicFileAttributes attrs = Files.readAttributes(path, BasicFileAttributes.class);

                System.out.println("File: " + path.getFileName());
                System.out.println("Size: " + attrs.size() + "bytes");

                if(attrs.isDirectory()){
                    System.out.println("Type: Directory");
                }else{
                    System.out.println("Type: Regular file");
                }

                System.out.println("Path: " + path.toAbsolutePath());

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

                System.out.println("Modified: " + sdf.format(attrs.lastModifiedTime().toMillis()));

                String perms =
                        (Files.isReadable(path) ? "r" : "-") +
                                (Files.isWritable(path) ? "w" : "-") +
                                (Files.isExecutable(path) ? "x" : "-");

                System.out.println("Permissions" + perms);
            } else if ( command.equals("dns") ) {

                System.out.println("Enter domain:");
                String domain = reader.readLine();

                InetAddress[] addresses =
                        InetAddress.getAllByName(domain);

                System.out.println(domain + "has " + addresses.length + "IP addresses.");

                for (InetAddress addr: addresses){
                    System.out.println(addr.getHostAddress());
                }
            }
            else if(command.equals("compare")){
                System.out.println("Enter first file: ");
                String file1 = reader.readLine();

                System.out.println("Enter second file: ");
                String file2 = reader.readLine();

                Path p1 = Paths.get(file1);
                Path p2 = Paths.get(file2);

                if (!Files.exists(p1) || !Files.exists(p2)) {
                    System.out.println("One or both files do not exist.");
                    return;
                }

                byte[] f1 = Files.readAllBytes(p1);
                byte[] f2 = Files.readAllBytes(p2);

                boolean identical = Arrays.equals(f1,f2);

                System.out.println("Files are identical: " + identical);

            }
            else{
                System.out.println("Unknown command.");
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}