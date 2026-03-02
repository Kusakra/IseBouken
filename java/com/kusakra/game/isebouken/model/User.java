package com.kusakra.game.isebouken.model;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * @author KUSA
 * 用户数据，包含所有用户信息，账号、角色、装备。
 */
@Getter
@Setter
public class User {
    String accountId;
    String accountName;
    String name;
    int id;
    int level;
    int exp;
    String occupation;

    Item item = new Item();
    List<Equipment> equipments = new ArrayList<>();

    public User(String accountId, String accountName, String name, int id, int level, int exp, String occupation) {
        this.accountId = accountId;
        this.accountName = accountName;
        this.name = name;
        this.id = id;
        this.level = level;
        this.exp = exp;
        this.occupation = occupation;
    }

    public void setItem(int coin, int diamond, int materialA, int materialB, int materialC) {
        item.setItem(coin, diamond, materialA, materialB, materialC);
    }

    public void addWeapon(long eid, int id, int level, int exp, String name, EquipType type, EquipRarity rarity,
                          String description, int atk, int acc, float cr, float cdr) {
        equipments.add(new WeaponEquip(eid, id, level, exp, name, type, rarity, description, atk, acc, cr, cdr));
    }

    public void addArmor(long eid, int id, int level, int exp, String name, EquipType type, EquipRarity rarity,
                         String description, int hp, int def, int pr, int mr, int fr, int eva) {
        equipments.add(new ArmorEquip(eid, id, level, exp, name, type, rarity, description, hp, def, pr, mr, fr, eva));
    }

    public void addOrnament(long eid, int id, int level, int exp, String name, EquipType type, EquipRarity rarity,
                            String description, int hp, int eva, float cr, float cdr) {
        equipments.add(new OrnamentEquip(eid, id, level, exp, name, type, rarity, description, hp, eva, cr, cdr));
    }

    /* 将查询出的装备对象添加至用户装备列表 */
    public void addEquipment(Equipment e) {
        switch (e.getType()){
            case WeaponPhysic:
            case WeaponMagic:
            case WeaponFlame:
                WeaponEquip we = (WeaponEquip)e;
                addWeapon(
                        we.getEid(),
                        we.getId(),
                        we.getLevel(),
                        we.getWa().getExp(),
                        we.getName(),
                        we.getType(),
                        we.getRarity(),
                        we.getDescription(),
                        we.getWa().getAtk(),
                        we.getWa().getAcc(),
                        we.getWa().getCr(),
                        we.getWa().getCdr()
                );
                return;
            case ArmorHead:
            case ArmorChest:
            case ArmorLeg:
            case ArmorFoot:
                ArmorEquip ae = (ArmorEquip)e;
                addArmor(
                        ae.getEid(),
                        ae.getId(),
                        ae.getLevel(),
                        ae.getAa().getExp(),
                        ae.getName(),
                        ae.getType(),
                        ae.getRarity(),
                        ae.getDescription(),
                        ae.getAa().getHp(),
                        ae.getAa().getDef(),
                        ae.getAa().getPr(),
                        ae.getAa().getMr(),
                        ae.getAa().getFr(),
                        ae.getAa().getEva()
                );
                return;
            case Ornament:
                OrnamentEquip oe = (OrnamentEquip)e;
                addOrnament(
                        oe.getEid(),
                        oe.getId(),
                        oe.getLevel(),
                        oe.getOa().getExp(),
                        oe.getName(),
                        oe.getType(),
                        oe.getRarity(),
                        oe.getDescription(),
                        oe.getOa().getHp(),
                        oe.getOa().getEva(),
                        oe.getOa().getCr(),
                        oe.getOa().getCdr()
                );
                return;
            default: System.out.println("EquipmentTypeError");
        }
    }

}







