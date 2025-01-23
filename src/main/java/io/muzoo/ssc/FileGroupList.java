package io.muzoo.ssc;

import java.util.ArrayList;
import java.util.List;

public class FileGroupList {
    private List<FileGroup> fileGroups;

    public FileGroupList(ArrayList<FileGroup> duplicates) {
        if (duplicates == null) {       //lazy
            this.fileGroups = new ArrayList<>();
        } else {
            this.fileGroups = new ArrayList<>(duplicates);
        }
    }

    public List<FileGroup> getFileGroups() {
        return fileGroups;
    }
}