package io.muzoo.ssc;

import io.muzoo.ssc.Strategy.ComparisonFactory;
import io.muzoo.ssc.Strategy.ComparisonStrategy;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.ParseException;

import java.nio.file.Files;
import java.nio.file.Path;

public class RunnerConfig {
    private final String[] args;
    private final OptionParser optionParser = new OptionParser();

    public RunnerConfig(String[] args) {
        this.args = args;
    }

    public void run() {
        Printer printer = null;
        try {
            CommandLine cmd = optionParser.parse(optionParser.getOptions(), args);
            printer = new Printer();

            if (!cmd.hasOption("f")) {
                System.out.println("[ERROR] Missing '-f' argument. The path must be specified.");
                printer.printHelp(optionParser.getOptions());
                return;
            }

            Path filePath = Path.of(cmd.getOptionValue("f"));

            if (!Files.exists(filePath))
            {
                System.out.println("[ERROR] Invalid path: " + filePath);
                printer.printHelp(optionParser.getOptions());
                return;
            }

            if (!Files.isDirectory(filePath))
            {
                System.out.println("[ERROR] Path is not a directory: " + filePath);
                printer.printHelp(optionParser.getOptions());
                return;
            }

            DuplicateFinder finder = new DuplicateFinder(null);
            finder.getFiles(filePath);
            printer.printInfo(finder.getFileCount(), finder.getTotalSize(), finder.getFolderCount());

            if (!cmd.hasOption("a")) {
                System.out.println("[ERROR] No '-a' argument provided. Won't check for duplicates.");
                printer.printHelp(optionParser.getOptions());
                return;
            }

            String algo = cmd.getOptionValue("a");
            ComparisonStrategy strategy = ComparisonFactory.comparisonstrategy(algo);
            if (strategy == null) {
                System.out.println("[ERROR] Invalid algorithm: " + algo);
                printer.printHelp(optionParser.getOptions());
                return;
            }

            finder = new DuplicateFinder(strategy);
            finder.getFiles(filePath);
            FileGroupList fileGroupList = finder.findDuplicates();

            if (cmd.hasOption("c")) {
                printer.printCount(fileGroupList);
            }

            if (cmd.hasOption("p")) {
                printer.printPaths(fileGroupList);
            }
        } catch (ParseException e) {
            System.out.println("[ERROR] No arguments detected !.");
            printer.printHelp(optionParser.getOptions());
        }
    }
}