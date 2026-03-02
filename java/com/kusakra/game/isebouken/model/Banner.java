package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;


/**
 * @author KUSA
 * 装备卡池
 */
@Getter
@Setter
public class Banner {
    private int bannerId;
    private String bannerName;
    // 使用权重值代替概率
    private Map<Integer, Integer> rates;
    private long startTime;
    private long endTime;
    private boolean isActive;
}
