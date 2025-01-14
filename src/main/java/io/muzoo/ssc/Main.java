package io.muzoo.ssc;

import io.muzoo.ssc.assignment.tracker.SscAssignment;
import org.apache.commons.cli.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


//class Commands{
//    static final Option count = new Option("c", "count", false, "count the number of duplicates");
//    static final Option algorithm = new Option("a", "algorithm", true, "specify the algorithm to use");
//    static final Option print = new Option("p", "print", false, "print relative paths of all duplicates grouped together");
//    static final Option path = new Option("f", "path", true, "specify the path to the target directory");
//}



public class Main  extends SscAssignment{
    public static void main(String[] args) {
        //System.out.println("Hello World\n");
        Options options = new Options();
        options.addOption(Option.builder("c").longOpt("count-duplicates")
                .desc("count the number of duplicates").build());
        options.addOption(Option.builder("a").longOpt("algorithm")
                .desc("specify the algorithm to use, with options like bbb, sha256, md5").build());
        options.addOption(Option.builder("p").longOpt("print").longOpt("print the number of total duplicates")
                .desc("print relative paths of all duplicates grouped together").build());
        options.addOption(Option.builder("f").hasArg(true).desc("specify the path to the target folder").build());


        CommandLineParser parser = new DefaultParser();
        HelpFormatter formatter = new HelpFormatter();

        try {
            CommandLine command = parser.parse(options, args);

//            if (command.hasOption("c")) {
//                System.out.println("Counting duplicates");
//                // do something
//            }
//            if (command.hasOption("a")) {
//                System.out.println("Using algorithm: " + command.getOptionValue("a"));
//                // do something
//            }
//            if (command.hasOption("p")) {
//                System.out.println("Printing duplicates");
//                // do something
//            }
//            if (command.hasOption("f")) {
//                System.out.println("Path: " + command.getOptionValue("f"));
//                // do something
//            }
            String folderPath = command.getOptionValue("f");
            String algorithm = command.getOptionValue("a");
            boolean count = command.hasOption("c");
            boolean print = command.hasOption("p");

            Path rootpath = Paths.get(folderPath);
            if (!Files.isDirectory(rootpath)){
                printHelp(options);
                throw new IllegalArgumentException("The path is not a directory");
            }
            if (algorithm == null){
                printInfo(folderPath);
            }
            else{
                switch (algorithm) {
                    case "bbb" -> {
                        if (count) {
                            countDuplicates(rootpath);
                        }
                        if (print) {
                            printDuplicates(rootpath);
                        }
                    }
                    case "sha256" -> {
                        if (count) {
                            countDuplicatesSha256(rootpath);
                        }
                        if (print) {
                            printDuplicatesSha256(rootpath);
                        }
                    }
                    case "md5" -> {
                        if (count) {
                            countDuplicatesMd5(rootpath);
                        }
                        if (print) {
                            printDuplicatesMd5(rootpath);
                        }
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
    }

    public static void printHelp(Options options){
        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp("java -jar ssc-assignment.jar", options);
    }

    public static void printInfo(String folderPath){
        // print the number of files and the size of the folder
    }
}
