package io.muzoo.ssc;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

// instances of fileItem
public class FileGroup {
//    private FileItem file1;
//    private FileItem file2;
    private List<FileItem> files;
    private String hash;

    public FileGroup(String hash) {
        this.hash = hash;
        this.files = new ArrayList<>();
    }

    public void addFile(FileItem file) {
        files.add(file);
    }

    public List<FileItem> getFiles() {
        return files;
    }

    public String getHash() {
        return this.hash;
    }

    public boolean contains(FileItem file) {
        return files.contains(file);
    }
}
