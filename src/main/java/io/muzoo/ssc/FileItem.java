package io.muzoo.ssc;

import java.nio.file.Path;

// store things like Path, relative path, and hash
public class FileItem {
    private Path path;
    private Path relativePath;
    private String hash;

    public FileItem(Path path, Path relativePath, String hash) {
        this.path = path;
        this.relativePath = relativePath;
        this.hash = hash;
    }

    public FileItem(Path file) {
        this.path = file;
    }

    public Path getPath() {
        return path;
    }
}

//    public Path getRelativePath() {
//        return relativePath;
//    }
//
//    public String getHash() {
//        return hash;
//    }
//}
