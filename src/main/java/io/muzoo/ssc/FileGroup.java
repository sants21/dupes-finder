package io.muzoo.ssc;
// instances of fileItem
public class FileGroup {
    private FileItem file1;
    private FileItem file2;

    public FileGroup(FileItem file1, FileItem file2) {
        this.file1 = file1;
        this.file2 = file2;
    }

    public FileItem getFile1() {
        return file1;
    }

    public FileItem getFile2() {
        return file2;
    }
}
