package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours, each with its hex code. An enum (unlike a String setter) cannot hold a typo
 * such as "#FF00000" or "redd": the compiler only accepts the colours listed here.
 */
public enum FlowerColor {
    RED("#FF0000"),
    BLUE("#0000FF"),
    WHITE("#FFFFFF"),
    YELLOW("#FFFF00");

    private final String code;

    FlowerColor(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return code;
    }
}
