package io.muzoo.ssc;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.google.common.hash.Hashing;
import io.muzoo.ssc.assignment.tracker.SscAssignment;
import org.apache.commons.cli.*;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main extends SscAssignment {

    private static int fileCount = 0;
    private static long totalSize = 0;
    private static int folderCount = 0;
    private static ArrayList<Path> files = new ArrayList<>();
    private static int countDuplicates = 0;
    private static HashMap<String, ArrayList<Path>> duplicates = new HashMap<>();

    public static void main(String[] args) {

        Options options = new Options();
        options.addOption(Option.builder("c").longOpt("count-duplicates")
                .desc("count the number of duplicates").build());
        options.addOption(Option.builder("a").longOpt("algorithm")
                .desc("specify the algorithm to use, with options like bbb, sha256, md5").hasArg(true).build());
        options.addOption(Option.builder("p").longOpt("print")
                .desc("print relative paths of all duplicates grouped together").build());
        options.addOption(Option.builder("f").longOpt("filePath").hasArg(true).desc("specify the path to the target folder").build());

        CommandLineParser parser = new DefaultParser();

        try {
            CommandLine command = parser.parse(options, args);

            String folderPath = command.getOptionValue("f");
            String algorithm = command.getOptionValue("a");
            boolean count = command.hasOption("c");
            boolean print = command.hasOption("p");

            if (folderPath == null) {
                printHelp(options);
                throw new IllegalArgumentException("The path must be specified");
            }

            Path rootPath = Paths.get(folderPath).normalize();

            if (!Files.exists(rootPath)) {
                printHelp(options);
                throw new IllegalArgumentException("The path does not exist: " + folderPath);
            }

            if (!Files.isDirectory(rootPath)) {
                printHelp(options);
                throw new IllegalArgumentException("The path is not a directory: " + folderPath);
            }

            if (algorithm == null || !(algorithm.equalsIgnoreCase("bbb") || algorithm.equalsIgnoreCase("sha256") || algorithm.equalsIgnoreCase("md5"))) {
                printHelp(options);
                throw new IllegalArgumentException("Invalid or missing algorithm. Specify one of: bbb, sha256, md5");
            }

            switch (algorithm.toLowerCase()) {
                case "bbb" -> {
                    if (count) {
                        hashing(rootPath, files, duplicates, "bbb");
                        countDuplicates = getCountDuplicates(duplicates);
                    }
                }
                case "sha256" -> {
                    if (count) {
                        hashing(rootPath, files, duplicates,"sha256");
                        countDuplicates = getCountDuplicates(duplicates);
                    }
                }
                case "md5" -> {
                    if (count) {
                        hashing(rootPath, files, duplicates, "md5");
                        countDuplicates = getCountDuplicates(duplicates);
                    }
                }
            }

            Files.walkFileTree(rootPath, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                    folderCount++;
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    fileCount++;
                    totalSize += Files.size(file);
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFileFailed(Path file, IOException exc) {
                    return FileVisitResult.CONTINUE;
                }
            });

            System.out.println("Number of files: " + fileCount);
            System.out.println("Total size (bytes): " + totalSize);
            System.out.println("Number of folders: " + folderCount);
            System.out.println("Number of duplicates: " + countDuplicates);

            if (print) {
                duplicates.forEach((hash, paths) -> {
                    if (paths.size() > 1) {
                        System.out.println("Duplicate group:");
                        paths.forEach(System.out::println);
                    }
                });
            }

        } catch (ParseException | IOException e) {
            System.out.println("Error: " + e.getMessage());
            printHelp(options);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printHelp(Options options) {
        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp("java -jar ssc-assignment.jar", options);
    }

    private static void hashing(Path rootPath, ArrayList<Path> files, HashMap<String, ArrayList<Path>> duplicates, String algorithm) throws IOException {
        runFile(rootPath, files);
        switch (algorithm) {
            case "bbb" -> {
                for (Path file : files) {
                    String key = hashForBBB(file);
                    duplicates.putIfAbsent(key, new ArrayList<>());
                    duplicates.get(key).add(file);
                }
            }
            case "sha256" -> {
                for (Path file : files) {
                    String key = HashForSHA256(file);
                    duplicates.putIfAbsent(key, new ArrayList<>());
                    duplicates.get(key).add(file);
                }
            }
            case "md5" -> {
                for (Path file : files) {
                    String key = HashForMD5(file);
                    duplicates.putIfAbsent(key, new ArrayList<>());
                    duplicates.get(key).add(file);
                }
            }
        }
//        for (Path file : files) {
//            String key = hashForBBB(file);
//            duplicates.putIfAbsent(key, new ArrayList<>());
//            duplicates.get(key).add(file);
//        }
    }

    private static int getCountDuplicates(HashMap<String, ArrayList<Path>> duplicates) {
        for (ArrayList<Path> value : duplicates.values()) {
            if (value.size() > 1) {
                countDuplicates++;
            }
        }
        return countDuplicates;
    }

//    private static String hashing(Path filePath, String algorithm) throws IOException {
//        switch (algorithm) {
//            case "bbb" -> {
//                return hashForBBB(filePath, algorithm);
//            }
//            case "sha256" -> {
//                return hashForSHA256(filePath, algorithm);
//            }
//            case "md5" -> {
//                return hashForMD5(filePath, algorithm);
//            }
//            default -> throw new IllegalArgumentException("Invalid algorithm: " + algorithm);
//        }
//    }

    private static String hashForBBB(Path filePath) throws IOException {
        // make a switch case for the algorithms bbb, sha256, md5 and use guava to hash sha246 and md5, for bbb it is completed
        StringBuilder sb = new StringBuilder();
        byte[] bytes = Files.readAllBytes(filePath);
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    private static String HashForSHA256(Path filePath) throws IOException {
        byte[] bytes = Files.readAllBytes(filePath);
        return Hashing.sha256().hashBytes(bytes).toString();
    }

    private static String HashForMD5(Path filePath) throws IOException {
        byte[] bytes = Files.readAllBytes(filePath);
        return Hashing.md5().hashBytes(bytes).toString();
    }
    
    private static void runFile(Path rootPath, ArrayList<Path> files) { // wont need the runFile method.
        try {
            Files.walkFileTree(rootPath, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    files.add(file);
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
