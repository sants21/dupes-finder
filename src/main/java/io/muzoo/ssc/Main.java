package io.muzoo.ssc;

import io.muzoo.ssc.assignment.tracker.SscAssignment;
import org.apache.commons.cli.*;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class Main extends SscAssignment {

    private static int fileCount = 0;
    private static long totalSize = 0;
    private static int folderCount = 0;

    public static void main(String[] args) {
        if (args.length == 0) {
            args = new String[]{"-f", "/Users/sant/Uni/Software System Construction/ssc-y24t2-duplicate-finder-cli-sants21/testing_folder2"}; // Replace with your actual test path
        }

        Options options = new Options();
        options.addOption(Option.builder("c").longOpt("count-duplicates")
                .desc("count the number of duplicates").build());
        options.addOption(Option.builder("a").longOpt("algorithm")
                .desc("specify the algorithm to use, with options like bbb, sha256, md5").build());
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

            Path rootPath = Paths.get(folderPath);
            if (!Files.isDirectory(rootPath)) {
                printHelp(options);
                throw new IllegalArgumentException("The path is not a directory");
            }

            if (algorithm == null) {
                printHelp(options);
                throw new IllegalArgumentException("The algorithm must be specified");
            }

            switch (algorithm) {
                case "bbb" -> {
                    if (count) {
                        count_bbb(rootPath);
                    }
                }
                case "sha256" -> {
                    if (count) {
                        count_sha256(rootPath);
                    }
                }
                case "md5" -> {
                    if (count) {
                        count_md5(rootPath);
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
            System.out.println("Number of folders: " + folderCount); // it counts the directory itself as 1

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

    public static void count_bbb
}
