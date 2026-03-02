package com.kusakra.game.isebouken.service;

import com.kusakra.game.isebouken.model.EquipRarity;
import com.kusakra.game.isebouken.model.EquipType;
import com.kusakra.game.isebouken.model.Equipment;
import com.kusakra.game.isebouken.model.User;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SortEquipment {

    /**
     * @author KUSA
     */ // 用来存放筛选后的装备（用于输出）
    static class EquipData {
        long eid;
        int id;
        int level;
        String name;
        EquipRarity rarity;
        EquipData(Equipment e) {
            this.eid = e.getEid();
            this.id = e.getId();
            this.level = e.getLevel();
            this.name = e.getName();
            this.rarity = e.getRarity();
        }
    }

    /* 返回json数组 */
    public static String sortEquipment(User user, String et) {
        if (user == null || user.getEquipments() == null) {
            // 空数组
            return "[]";
        }

        // Weapon
        List<EquipData> result = new ArrayList<>();
        if (Objects.equals(et, "weapon")) {
            for (Equipment e : user.getEquipments()) {
                if (e != null) {
                    if(e.getType() == EquipType.WeaponPhysic ||
                            e.getType() == EquipType.WeaponFlame ||
                            e.getType() == EquipType.WeaponMagic) {
                        result.add(new EquipData(e));
                    }

                }
            }
            Gson gson = new Gson();
            return gson.toJson(result);
        }

        // other
        EquipType targetType;
        switch (et) {
            case "head": targetType = EquipType.ArmorHead; break;
            case "chest": targetType = EquipType.ArmorChest; break;
            case "leg": targetType = EquipType.ArmorLeg; break;
            case "foot": targetType = EquipType.ArmorFoot; break;
            case "ornament": targetType = EquipType.Ornament; break;
            default: return "[]";
        }
        // 遍历用户装备并筛选
        for (Equipment e : user.getEquipments()) {
            if (e != null && e.getType() == targetType) {
                result.add(new EquipData(e));
            }
        }
        Gson gson = new Gson();
        return gson.toJson(result);
    }

}
