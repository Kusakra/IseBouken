package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author KUSA
 */
@Getter
@Setter
public class OrnamentEquip extends Equipment {
    OrnamentAttr oa;

    public OrnamentEquip(long eid, int id, int level, int exp, String name, EquipType type, EquipRarity rarity, String description,
                         int hp, int eva, float cr, float cdr) {
        super(eid, id, level, name, type, rarity, description);
        oa = new OrnamentAttr(exp, hp, eva, cr, cdr);
    }
}
