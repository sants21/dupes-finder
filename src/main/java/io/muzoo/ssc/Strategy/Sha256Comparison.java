package io.muzoo.ssc.Strategy;

import io.muzoo.ssc.FileItem;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Sha256Comparison implements ComparisonStrategy { // have to implement lazy initialization and use inputstream

    @Override
    public boolean compare(FileItem file1, FileItem file2) {
        try {
            String hash1 = getSha256(file1);
            String hash2 = getSha256(file2);
            return hash1.equals(hash2);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public String computeHash(Path path) throws Exception {

        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        try (InputStream fis = Files.newInputStream(path)) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                digest.update(buffer, 0, bytesRead);
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Unable to read file: " + path);
            e.printStackTrace();
        }

        byte[] hashBytes = digest.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
    private String getSha256(FileItem file) throws Exception {
        if (file.getChecksum() == null) {
            file.setChecksum(computeHash(file.getPath()));
        }
        return file.getChecksum();
    }
}