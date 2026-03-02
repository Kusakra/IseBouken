package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author KUSA
 * 存储角色升级数据，所有角色统一
 */
@Getter
@Setter
public class CharacterGrowth {
    int reqExp;
    int hp;
    int atk;
    int def;

    public static int pr;
    public static int mr;
    public static int fr;
    public static int acc;
    public static int eva;
    public static float cr;
    public static float cdr;

    public CharacterGrowth(int reqExp, int hp, int atk, int def) {
        this.reqExp = reqExp;
        this.hp = hp;
        this.atk = atk;
        this.def = def;
    }
}
