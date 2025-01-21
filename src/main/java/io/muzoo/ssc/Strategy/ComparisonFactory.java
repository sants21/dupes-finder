package io.muzoo.ssc.Strategy;


public class ComparisonFactory { // check animal factory

    public static comparisonstrategy(String strategy) {
        switch (strategy) {
            {
                case "ByteByByteComparison":
                    return new ByteByByteComparison();
                case "Sha256Comparison":
                    return new Sha256Comparison();
                default:
                    return null;
            }
        }
    }
}
