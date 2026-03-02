package com.kusakra.game.isebouken.util;

import java.security.SecureRandom;

public class Random {
    private static final SecureRandom random = new SecureRandom();
    public static int getRandomInt(int weight) {
        return random.nextInt(weight);
    }
    /* 根据时间戳和随机数生成武器ID */
    public static long getEquipId() {

        return random.nextLong();
    }
}
