package sample;
public enum StatusV2 {
    ACTIVE(1, "1"), INACTIVE(0, "0");

    private final long value;
    private final String message;

    StatusV2(long value, String message) {
        this.value = value;
        this.message = message;
    }

    public long getValue() {
        return value;
    }

    public String getMessage() {
        return message;
    }
}