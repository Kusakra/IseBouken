package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

/**
 * @author KUSA
 */
@Getter
@Setter
public class Equipment {
    long eid;
    int id;
    int level;
    String name;
    EquipType type;
    EquipRarity rarity;
    String description;

    public Equipment(long eid, int id, int level, String name, EquipType type, EquipRarity rarity, String description) {
        this.eid = eid;
        this.id = id;
        this.level = level;
        this.name = name;
        this.type = type;
        this.rarity = rarity;
        this.description = description;
    }

    public int getExp() {
        return switch (type) {
            case WeaponPhysic, WeaponFlame, WeaponMagic ->  this.getWa().getExp();
            case ArmorHead, ArmorChest, ArmorLeg, ArmorFoot -> this.getAa().getExp();
            case Ornament -> this.getOa().getExp();
        };
    }

    public WeaponAttr getWa(){
        return null;
    }

    public ArmorAttr getAa(){
        return null;
    }

    public OrnamentAttr getOa(){
        return null;
    }
}
