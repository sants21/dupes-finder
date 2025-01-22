package io.muzoo.ssc;

import java.nio.file.Path;

// store things like Path, relative path, and hash
public class FileItem {
    private Path path;
    private Path relativePath;
    private String checksum; // for both sha256 and md5

//    public FileItem(Path path, Path relativePath){
//        this.path = path;
//        this.relativePath = relativePath;
//        this.checksum = null;
//    }

    public FileItem(Path file) {
        this.path = file;
        this.checksum = null;
    }

    public Path getPath() {
        return path;
    }

    public String getChecksum(){
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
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
