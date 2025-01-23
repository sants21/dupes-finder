package io.muzoo.ssc.Strategy;

import io.muzoo.ssc.FileItem;
import org.apache.commons.io.FileUtils;
import java.io.IOException;
import java.nio.file.Path;

public class ByteByByteComparison implements ComparisonStrategy {
    @Override
    public boolean compare(FileItem file1, FileItem file2) {
        try {
            return FileUtils.contentEquals(file1.getPath().toFile(), file2.getPath().toFile());
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public String computeHash(Path path) throws Exception {
        return ""; // not in used
    }
}