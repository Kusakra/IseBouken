package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author KUSA
 */
@Getter
@Setter
public class ArmorEquip extends Equipment {
    ArmorAttr aa;

    public ArmorEquip(long eid, int id, int level, int exp, String name, EquipType type, EquipRarity rarity, String description,
                      int hp, int def, int pr, int mr, int fr, int eva) {
        super(eid, id, level, name, type, rarity, description);
        aa = new ArmorAttr(exp, hp, def, pr, mr, fr, eva);
    }
}
