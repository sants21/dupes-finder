package io.muzoo.ssc;

import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Options;

public class Printer {
    private static void printHelp(Options options) {
        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp("java -jar ssc-assignment.jar", options);
    }

    private static void printpaths(FileGroupList fileGroupList){
        return;
    }
}
