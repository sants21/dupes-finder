package io.muzoo.ssc;

import io.muzoo.ssc.Strategy.ComparisonStrategy;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

public class DuplicateFinder {
    ComparisonStrategy algorithm;
    boolean countorNot = false;
    List<FileItem> files;


    public DuplicateFinder(ComparisonStrategy algorithm) {
        this.algorithm = algorithm;
    }

    public DuplicateFinder(ComparisonStrategy a, boolean count) {
        this.algorithm = a;
        this.countorNot = count;
    }

    public FileGroupList getFiles(Path path) {
        try {
            Files.walkFileTree(path, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    if (attrs.isRegularFile()) {
                        files.add(new FileItem(file));
                    }
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


}
