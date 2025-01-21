package io.muzoo.ssc.Strategy;

import io.muzoo.ssc.FileItem;

public interface ComparisonStrategy {

    boolean compare(FileItem file1, FileItem file2);
}