package com.kusakra.game.isebouken.util;

import com.kusakra.game.isebouken.model.EquipGrowth;
import com.kusakra.game.isebouken.model.Equipment;
import com.kusakra.game.isebouken.model.Item;
import com.kusakra.game.isebouken.model.User;

import java.util.List;

/**
 * @author KUSA
 */
public class EquipManager {
    // 获取装备详情
    public static Equipment getEquip(User user, long eid){
        for (Equipment equip : user.getEquipments()) {
            if (equip.getEid() == eid) {
                return equip;
            }
        }
        return null;
    }

    // 装备升级，更新装备信息
    public static void updateEquip(User user, Equipment equip){
        List<Equipment> equips = user.getEquipments();
        for (int i = 0; i < equips.size(); i++) {
            if (equips.get(i).getEid() == equip.getEid()) {
                equips.set(i, equip);
                return;
            }
        }
        System.out.println("Equipment not found");
    }

    // 计算exp点经验能升级至多少
    public static Equipment calculateExp(Equipment equip, int exp){
        int curLevel = equip.getLevel();
        int curExp = equip.getExp();
        int nextExp;
        EquipGrowth eg = GameDateLoader.egMap.get(equip.getId());
        while (curLevel < GameDateLoader.EquipLevel){
            nextExp = eg.eaMap.get(curLevel).getExp();
            if (exp < nextExp - curExp){break;}
            curExp = 0;
            curLevel++;
            exp -= nextExp;
        }
        if (curLevel == GameDateLoader.EquipLevel){
            return GameDateLoader.getEquipment(equip.getEid(), equip.getId(), curLevel, exp + curExp);
        }
        else {
            return GameDateLoader.getEquipment(equip.getEid(), equip.getId(), curLevel, exp);
        }
    }

    public static int nextExp(Equipment equip){
        return GameDateLoader.egMap.get(equip.getId()).eaMap.get(equip.getLevel()).getExp();
    }
}
