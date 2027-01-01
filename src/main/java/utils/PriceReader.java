package utils;

public final class PriceReader {
    private PriceReader() {}

    public static double read(String text) {
        return Double.parseDouble(text.substring(text.indexOf('$') + 1).trim());
    }

    public static double round2(double value) {
        return Math.round(value * 100) / 100.0;
    }
}
