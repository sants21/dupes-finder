package io.muzoo.ssc;

import com.google.common.hash.Hashing;
import io.muzoo.ssc.assignment.tracker.SscAssignment;
import org.apache.commons.cli.*;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.HashMap;
import java.text.NumberFormat;

public class Main extends SscAssignment {

//    private static int fileCount = 0;
//    private static long totalSize = 0;
//    private static int folderCount = 0;
//    private static ArrayList<Path> files = new ArrayList<>();
//    private static int countDuplicates = 0;
//    private static HashMap<String, ArrayList<Path>> duplicates = new HashMap<>();
//
//    public static void main(String[] args) {
//
//        Options options = new Options();
//        options.addOption(Option.builder("c").longOpt("count-duplicates")
//                .desc("count the number of duplicates").build());
//        options.addOption(Option.builder("a").longOpt("algorithm")
//                .desc("specify the algorithm to use, with options like bbb, sha256, md5").hasArg(true).build());
//        options.addOption(Option.builder("p").longOpt("print")
//                .desc("print relative paths of all duplicates grouped together").build());
//        options.addOption(Option.builder("f").longOpt("filePath").hasArg(true).desc("specify the path to the target folder").build());
//
//        CommandLineParser parser = new DefaultParser();
//
//        try {
//            CommandLine command = parser.parse(options, args);
//
//            String folderPath = command.getOptionValue("f");
//            String algorithm = command.getOptionValue("a");
//            boolean count = command.hasOption("c");
//            boolean print = command.hasOption("p");
//
//            if (folderPath == null) {
//                printHelp(options);
//                throw new IllegalArgumentException("The path must be specified");
//            }
//
//            Path rootPath = Paths.get(folderPath).normalize();
//
//            if (!Files.exists(rootPath)) {
//                printHelp(options);
//                throw new IllegalArgumentException("The path does not exist: " + folderPath);
//            }
//
//            if (!Files.isDirectory(rootPath)) {
//                printHelp(options);
//                throw new IllegalArgumentException("The path is not a directory: " + folderPath);
//            }
//
//            Files.walkFileTree(rootPath, new SimpleFileVisitor<Path>() {
//                @Override
//                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
//                    folderCount++;
//                    return FileVisitResult.CONTINUE;
//                }
//
//                @Override
//                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
//                    fileCount++;
//                    totalSize += Files.size(file);
//                    files.add(file);
//                    return FileVisitResult.CONTINUE;
//                }
//
//                @Override
//                public FileVisitResult visitFileFailed(Path file, IOException exc) {
//                    return FileVisitResult.CONTINUE;
//                }
//            });
//            NumberFormat formatter = NumberFormat.getInstance();
//
//            System.out.println("Number of files: " + formatter.format(fileCount));
//            System.out.println("Total size (bytes): " + formatter.format(totalSize));
//            System.out.println("Number of folders: " + formatter.format(folderCount));
//
//            if (algorithm == null || !(algorithm.equalsIgnoreCase("bbb") || algorithm.equalsIgnoreCase("sha256") || algorithm.equalsIgnoreCase("md5"))) {
//                printHelp(options);
//                throw new IllegalArgumentException("Invalid or missing algorithm. Specify one of: bbb, sha256, md5");
//            }
//            switch (algorithm.toLowerCase()) {
//                case "bbb" -> {
//                    hashing(files, duplicates, "bbb");
//                    countDuplicates = getCountDuplicates(duplicates);
//                }
//                case "sha256" -> {
//                    hashing(files, duplicates, "sha256");
//                    countDuplicates = getCountDuplicates(duplicates);
//                }
//                case "md5" -> {
//                    hashing(files, duplicates, "md5");
//                    countDuplicates = getCountDuplicates(duplicates);
//                }
//            }
//
//            if (count) {
//                System.out.println("Number of duplicates: " + countDuplicates);
//            }
//
//            if (print) {
//                System.out.println("Duplicate files:");
//                printDuplicates(duplicates);
//            }
//
//        } catch (ParseException | IOException e) {
//            System.out.println("Error: " + e.getMessage());
//            printHelp(options);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Error: " + e.getMessage());
//        }
//    }
//
//    private static void printHelp(Options options) {
//        HelpFormatter formatter = new HelpFormatter();
//        formatter.printHelp("java -jar ssc-assignment.jar", options);
//    }
//
//    private static void hashing(ArrayList<Path> files, HashMap<String, ArrayList<Path>> duplicates, String algorithm) throws IOException {
//        switch (algorithm) {
//            case "bbb" -> {
//                for (Path file : files) {
//                    String key = hashForBBB(file);
//                    duplicates.putIfAbsent(key, new ArrayList<>());
//                    duplicates.get(key).add(file);
//                }
//            }
//            case "sha256" -> {
//                for (Path file : files) {
//                    String key = HashForSHA256(file);
//                    duplicates.putIfAbsent(key, new ArrayList<>());
//                    duplicates.get(key).add(file);
//                }
//            }
//            case "md5" -> {
//                for (Path file : files) {
//                    String key = HashForMD5(file);
//                    duplicates.putIfAbsent(key, new ArrayList<>());
//                    duplicates.get(key).add(file);
//                }
//            }
//        }
//    }
//
//    private static int getCountDuplicates(HashMap<String, ArrayList<Path>> duplicates) {
//        for (ArrayList<Path> value : duplicates.values()) {
//            if (value.size() > 1) {
//                countDuplicates++;
//            }
//        }
//        return countDuplicates;
//    }
//
//    private static void printDuplicates(HashMap<String, ArrayList<Path>> duplicates) {
//        for (String key : duplicates.keySet()) {
//            ArrayList<Path> paths = duplicates.get(key);
//            if (paths.size() > 1) {
//                System.out.println(" ");
//                System.out.println("====================================");
//                for (Path path : paths) {
//                    int times = paths.indexOf(path);
//                    if (times == paths.size() - 1){
//                        System.out.print(path);
//                    }
//                    else {
//                        System.out.print(path + " + ");
//                    }
//                }
//            }
//        }
//    }
//
//    private static String hashForBBB(Path filePath) throws IOException {
//        StringBuilder sb = new StringBuilder();
//        byte[] bytes = Files.readAllBytes(filePath);
//        for (byte b : bytes) {
//            sb.append(String.format("%02x", b));
//        }
//        return sb.toString();
//    }
//
//    private static String HashForSHA256(Path filePath) throws IOException {
//        byte[] bytes = Files.readAllBytes(filePath);
//        return Hashing.sha256().hashBytes(bytes).toString();
//    }
//
//    private static String HashForMD5(Path filePath) throws IOException {
//        byte[] bytes = Files.readAllBytes(filePath);
//        return Hashing.md5().hashBytes(bytes).toString();
//    }
//}

    public static void main(String[] args) {
        String path = "C:\\Users\\User\\Desktop\\test";
        String algorithm = "bbb";
        Option option = new Option("c", "count-duplicates", false, "count the number of duplicates");

        RunnerConfig runnerConfig = new RunnerConfig(options);
        runnerConfig.buildFiner(args);
        DuplicateFinder duplicateFinder = new DuplicateFinder(runnerConfig);
        duplicateFinder.find(runnerConfig);
        duplicateFinder.print(printer);
    }
}
