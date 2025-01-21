package io.muzoo.ssc.Strategy;

public class MD5Comparison implements ComparisonStrategy{

    @Override
    public Object compare(byte[] file1, byte[] file2) {
        return null;
    }

    @Override
    public boolean compare(String file1, String file2) {
        return false;
    }
}
