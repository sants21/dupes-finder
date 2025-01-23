package io.muzoo.ssc;

import io.muzoo.ssc.Strategy.ByteByByteComparison;
import io.muzoo.ssc.Strategy.ComparisonStrategy;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;

public class DuplicateFinder {

    private ComparisonStrategy algorithm;
    private ArrayList<FileItem> files = new ArrayList<>();
    private int fileCount = 0;
    private int folderCount = 0;
    private long totalSize = 0;
    private int countDuplicates = 0;
    private ArrayList<FileGroup> duplicates = new ArrayList<>();

    public DuplicateFinder(ComparisonStrategy algorithm) {
        this.algorithm = algorithm;
    }

    public FileGroupList getFiles(Path path) {
        files.clear();
        fileCount = 0;
        totalSize = 0;
        folderCount = 0;
        duplicates.clear();

        try {
            Files.walkFileTree(path, new SimpleFileVisitor<>() {
                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                    folderCount++;
                    return FileVisitResult.CONTINUE;
                }

                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    FileItem fileItem = new FileItem(file);
                    fileCount++;
                    totalSize += Files.size(file);
                    files.add(fileItem);
                    return FileVisitResult.CONTINUE;
                }

                public FileVisitResult visitFileFailed(Path file, IOException exc) {
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }

        return new FileGroupList(duplicates);
    }

    public FileGroupList findDuplicates() {
        duplicates = new ArrayList<>();
        countDuplicates = 0;

        if (files.isEmpty()) {
            return new FileGroupList(duplicates);
        }

        for (int i = 0; i < files.size(); i++) {
            FileItem file1 = files.get(i);
            for (int j = i + 1; j < files.size(); j++) {
                FileItem file2 = files.get(j);

                if (algorithm.compare(file1, file2)) {
                    FileGroup fileGroup = findOrCreateFileGroup(duplicates, file1);
                    fileGroup.addFile(file2);
                }
            }
        }

        countDuplicates = duplicates.size();
        return new FileGroupList(duplicates);
    }

    public FileGroup findOrCreateFileGroup(ArrayList<FileGroup> groups, FileItem file) {

        if (algorithm instanceof ByteByByteComparison) {
            for (FileGroup fileGroup : groups) {
                FileItem representative = fileGroup.getFiles().get(0);

                if (algorithm.compare(representative, file)) {
                    fileGroup.addFile(file);
                    return fileGroup;
                }
            }
            FileGroup fileGroup = new FileGroup("NO_HASH_BBB_"); // in case of bbb -> no hash
            fileGroup.addFile(file);
            groups.add(fileGroup);
            return fileGroup;
        }
        for (FileGroup fileGroup : groups) {
            if (fileGroup.getHash().equals(file.getChecksum())) {
                fileGroup.addFile(file);
                return fileGroup;
            }
        }
        FileGroup fileGroup = new FileGroup(file.getChecksum());
        fileGroup.addFile(file);
        groups.add(fileGroup);
        return fileGroup;
    }

    public void print() {
        System.out.println("Number of files: " + fileCount);
        System.out.println("Total size (bytes): " + totalSize);
        System.out.println("Number of folders: " + folderCount);
        System.out.println("Number of duplicates: " + countDuplicates);

        if (duplicates.isEmpty()) {
            System.out.println("No duplicate files found.");
            return;
        }

        System.out.println("Duplicate files:");
        for (FileGroup fileGroup : duplicates) {
            System.out.println(fileGroup.getHash());
            for (FileItem file : fileGroup.getFiles()) {
                System.out.println(file.getPath());
            }
        }
    }
}