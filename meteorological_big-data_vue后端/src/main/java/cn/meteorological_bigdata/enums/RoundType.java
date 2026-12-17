package cn.meteorological_bigdata.enums;

public enum RoundType {
    ROUND_UP(0),
    ROUND_DOWN(1),
    ROUND_CEILING(2),
    ROUND_FLOOR(3),
    ROUND_HALF_UP(4),
    ROUND_HALF_DOWN(5),
    ROUND_HALF_EVEN(6),
    ROUND_UNNECESSARY(7);

    private int value;

    private RoundType(int v) {
        this.value = v;
    }

    public int getValue() {
        return this.value;
    }
}
