package io.muzoo.ssc;

import org.apache.commons.cli.*;

public class OptionParser {

    private final Options options;

    public OptionParser() {
        options = new Options();
        buildOptions();
    }

    private void buildOptions() {
        options.addOption(Option.builder("c").longOpt("count-duplicates")
                .desc("count the number of duplicates").build());
        options.addOption(Option.builder("a").longOpt("algorithm")
                .desc("specify the algorithm to use, with options like bbb, sha256, md5").hasArg(true).build());
        options.addOption(Option.builder("p").longOpt("print")
                .desc("print relative paths of all duplicates grouped together").build());
        options.addOption(Option.builder("f").longOpt("filePath").hasArg(true).desc("specify the path to the target folder").build());
    }

    public CommandLine parse(Options options, String[] args) throws ParseException {
        CommandLineParser parser = new DefaultParser();
        return parser.parse(options, args);
    }

    public Options getOptions() {
        return options;
    }
}