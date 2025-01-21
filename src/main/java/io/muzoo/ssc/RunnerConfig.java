package io.muzoo.ssc;

import io.muzoo.ssc.Strategy.ComparisonFactory;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.HelpFormatter;

import java.nio.file.Path;

public class RunnerConfig {
    private String[] args;
    private OptionParser optionParser = new OptionParser();

    public RunnerConfig(String[] args) {
        this.args = args;
    }

    public void run() {
        try {
            CommandLine cmd = optionParser.parse(optionParser.getOptions(), args);
            ComparisonFactory factory = new ComparisonFactory();
            FileGroupList fileGroupList = new FileGroupList();
            HelpFormatter formatter = new HelpFormatter();
            Printer printer = new Printer();

            if (cmd.hasOption("f")) {
                if (cmd.hasOption("a")) {
                    DuplicateFinder finder = new DuplicateFinder(factory.comparisonstrategy(cmd.getOptionValue("a")));
                    fileGroupList = finder.getFiles(Path.of(cmd.getOptionValue("f")));
                }

                if (cmd.hasOption("c")) {
                    printer.printCount();
                }

                if (cmd.hasOption("p")) {
                    printer.printPaths(fileGroupList);
                }
            } else {
                formatter.printHelp("ssc-hw", optionParser.getOptions());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
