package io.muzoo.ssc.Strategy;

public class ComparisonFactory {

    public static ComparisonStrategy comparisonstrategy(String strategy) {
        return switch (strategy) {
            case "ByteByByteComparison" -> new ByteByByteComparison();
            case "Sha256Comparison" -> new Sha256Comparison();
            case "MD5Comparison" -> new MD5Comparison();
            default -> null;
        };
    }
}