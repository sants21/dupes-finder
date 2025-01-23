package io.muzoo.ssc;

import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Options;

public class Printer {
    public static void printHelp(Options options) {
        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp("java -jar ssc-assignment.jar", options);
    }

    public static void printPaths(FileGroupList fileGroupList){
        for (FileGroup group : fileGroupList.getFileGroups()) {
            System.out.println("Group: " );
            for (FileItem file : group.getFiles()) {
                System.out.println(file.getPath());
            }
        }
    }

    public static void printCount(FileGroupList fileGroupList) {
        System.out.println("Number of duplicate groups: " + fileGroupList.getFileGroups().size());
    }
}
