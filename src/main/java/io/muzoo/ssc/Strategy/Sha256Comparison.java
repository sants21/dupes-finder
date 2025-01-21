package io.muzoo.ssc.Strategy;

import io.muzoo.ssc.FileItem;

public class Sha256Comparison implements ComparisonStrategy {


    @Override
    public boolean compare(FileItem file1, FileItem file2) {
        return false;
    }
}
