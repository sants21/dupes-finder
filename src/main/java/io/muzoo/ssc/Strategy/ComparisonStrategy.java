package io.muzoo.ssc.Strategy;

import io.muzoo.ssc.FileItem;

import java.io.IOException;
import java.nio.file.Path;

public interface ComparisonStrategy {

    boolean compare(FileItem file1, FileItem file2);

    String computeHash(Path path) throws Exception;
}