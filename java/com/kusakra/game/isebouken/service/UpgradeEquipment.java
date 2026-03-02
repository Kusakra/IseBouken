package com.kusakra.game.isebouken.service;

import com.kusakra.game.isebouken.model.Equipment;
import com.kusakra.game.isebouken.model.User;
import com.kusakra.game.isebouken.util.EquipManager;
import com.kusakra.game.isebouken.util.ItemManager;

/**
 * @author KUSA
 */
public class UpgradeEquipment {
    public static Equipment upgradeEquip(User user, Equipment equip, int mtA, int mtB, int mtC) {
        if (ItemManager.upgradeEquipment(user, mtA, mtB, mtC)) {
            Equipment newEquip = EquipManager.calculateExp(equip, ItemManager.calcExp(mtA, mtB, mtC));
            EquipManager.updateEquip(user, newEquip);
            return newEquip;
        }
        return null;
    }
}
