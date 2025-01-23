package io.muzoo.ssc;

import io.muzoo.ssc.Strategy.ComparisonFactory;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.ParseException;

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
            HelpFormatter formatter = new HelpFormatter();
            Printer printer = new Printer();

            if (cmd.hasOption("f")) {
                if (cmd.hasOption("a")) {
                    DuplicateFinder finder = new DuplicateFinder(factory.comparisonstrategy(cmd.getOptionValue("a")));

                    finder.getFiles(Path.of(cmd.getOptionValue("f")));

                    FileGroupList fileGroupList = finder.findDuplicates();
                    Printer.printCount(fileGroupList);

                    Printer.printCount(fileGroupList);
                } else {
                    formatter.printHelp("ssc-hw2", optionParser.getOptions());
                }
            }
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
