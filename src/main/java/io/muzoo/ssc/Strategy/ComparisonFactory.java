package io.muzoo.ssc.Strategy;

public class ComparisonFactory {

    public static ComparisonStrategy comparisonstrategy(String strategy) {
        return switch (strategy) {
            case "bbb" -> new ByteByByteComparison();
            case "sha256" -> new Sha256Comparison();
            case "md5" -> new MD5Comparison();
            default -> null;
        };
    }
}