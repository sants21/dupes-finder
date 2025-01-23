package io.muzoo.ssc.Strategy;

import io.muzoo.ssc.FileItem;

import java.io.FileInputStream;
import java.nio.file.Path;
import java.security.MessageDigest;

public class MD5Comparison implements ComparisonStrategy { // have to implement lazy initialization and use inputstream


    @Override
    public boolean compare(FileItem file1, FileItem file2) {
        try {
            String hash1 = getMD5(file1);
            String hash2 = getMD5(file2);
            return hash1.equals(hash2);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private String getMD5(FileItem file) throws Exception {
        if (file.getChecksum() == null) {
            file.setChecksum(computeHash(file.getPath()));
        }
        return file.getChecksum();
    }

    @Override
    public String computeHash(Path path) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");

        try (FileInputStream is = new FileInputStream(path.toFile())) {
            byte[] data = new byte[8192];
            int read;
            while ((read = is.read(data)) != -1) {
                md.update(data, 0, read);
            }
        }
        byte[] hashBytes = md.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}