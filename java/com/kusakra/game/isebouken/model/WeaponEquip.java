package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author KUSA
 */
@Getter
@Setter
public class WeaponEquip extends Equipment {
    WeaponAttr wa;

    public WeaponEquip(long eid, int id, int level, int exp, String name, EquipType type, EquipRarity rarity, String description,
                       int atk, int acc, float cr, float cdr) {
        super(eid, id, level, name, type, rarity, description);
        wa = new WeaponAttr(exp, atk, acc, cr, cdr);
    }
}