package io.muzoo.ssc;

import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Options;

import java.text.NumberFormat;
import java.util.List;

public class Printer {
    static NumberFormat formatter = NumberFormat.getInstance();
    public static void printHelp(Options options) {
        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp("java -jar ssc-assignment.jar", options);
    }

    public static void printPaths(FileGroupList fileGroupList) {
        for (FileGroup group : fileGroupList.getFileGroups()) {
            List<FileItem> files = group.getFiles();

            if (files.size() > 1) {
                System.out.println("\n====================================");

                for (int i = 0; i < files.size(); i++) {
                    System.out.print(files.get(i).getPath());

                    if (i < files.size() - 1) {
                        System.out.print(" + ");
                    }
                }
                System.out.println();
            }
        }
    }

    public static void printCount(FileGroupList fileGroupList) {
        System.out.println("Number of duplicate groups: " + formatter.format(fileGroupList.getFileGroups().size()));
    }

    public static void printInfo(int fileCount, long totalSize, int folderCount) {
        System.out.println("Number of files: " + formatter.format(fileCount));
        System.out.println("Total size (bytes): " + formatter.format(totalSize));
        System.out.println("Number of folders: " + formatter.format(folderCount));
    }
}
