package cn.meteorological_bigdata.entity.untilEntity;

import java.util.Random;

public class Randoms {
    private static final Random RANDOM = new Random();
    private static final char[] ALPHA = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'G', 'K', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'm', 'n', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '2', '3', '4', '5', '6', '7', '8', '9'};

    Randoms() {
    }

    protected static final int num(int min, int max) {
        return min + RANDOM.nextInt(max - min);
    }

    protected static final int num(int num) {
        return RANDOM.nextInt(num);
    }

    protected static final char alpha() {
        return ALPHA[num(0, ALPHA.length)];
    }
}
