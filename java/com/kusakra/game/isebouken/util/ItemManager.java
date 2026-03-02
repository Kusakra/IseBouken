package com.kusakra.game.isebouken.util;

import com.kusakra.game.isebouken.model.User;

/**
 * @author KUSA
 * 管理玩家物品获取和消耗
 */
public class ItemManager {
    // 物品发放
    public static void addCoin(User user, int quantity) {
        user.getItem().setCoin(quantity + user.getItem().getCoin());
    }

    public static void addDiamond(User user, int quantity) {
        user.getItem().setDiamond(quantity + user.getItem().getDiamond());
    }

    public static void addMaterialA(User user, int quantity) {
        user.getItem().setMaterialA(quantity + user.getItem().getMaterialA());
    }

    public static void addMaterialB(User user, int quantity) {
        user.getItem().setMaterialB(quantity + user.getItem().getMaterialB());
    }

    public static void addMaterialC(User user, int quantity) {
        user.getItem().setMaterialC(quantity + user.getItem().getMaterialC());
    }

    // 管理抽卡
    public static boolean rollEquipment(User user, int times){
        if (user.getItem().getDiamond() >= 90 * times) {
            user.getItem().setDiamond(user.getItem().getDiamond() - 90 * times);
            return true;
        }
        return false;
    }

    // 计算经验
    public static int calcExp(int mtA, int mtB, int mtC) {
        return mtA * 50 + mtB * 200 + mtC * 500;
    }

    public static boolean upgradeEquipment(User user, int mtA, int mtB, int mtC) {
        if (user.getItem().hasMat(mtA, mtB, mtC)) {
            user.getItem().setMaterialA(user.getItem().getMaterialA() - mtA);
            user.getItem().setMaterialB(user.getItem().getMaterialB() - mtB);
            user.getItem().setMaterialC(user.getItem().getMaterialC() - mtC);
            return true;
        }
        return false;
    }
}
