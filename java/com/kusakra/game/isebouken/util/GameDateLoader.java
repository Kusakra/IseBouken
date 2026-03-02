package com.kusakra.game.isebouken.util;

import com.kusakra.game.isebouken.model.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

/**
 * @author KUSA
 * 加载游戏数据，包括所有装备成长数据、角色成长数据、卡池数据。
 */
public class GameDateLoader {
    static int CharacterLevel = 20;
    // Eid
    static int Equipments = 30;
    static int EquipLevel = 10;
    static int BannerCount = 1;
    // CharacterGrowth  <level, attr>
    public static Map<Integer, CharacterGrowth> cgMap;
    // <ID, Equip>
    public static Map<Integer, EquipGrowth> egMap;
    // 仅测试卡池
    public static Banner banners;

    // 加载数据
    static {
        try {
            loadCharacterData();
            loadEquipData();
            loadBannerData();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean isMaxEquipLevel(int level) {
        return level == EquipLevel;
    };

    // 返回 JSONObject
    static JSONObject loadJson(String fileName) throws IOException {
        InputStream is = GameDateLoader.class.getClassLoader().getResourceAsStream(fileName);
        String text = new String(is.readAllBytes(), StandardCharsets.UTF_8);
        return JSON.parseObject(text);
    }

    static EquipType str2Type(String str) {
        switch (str) {
            case "武器物理": return EquipType.WeaponPhysic;
            case "武器法术": return EquipType.WeaponMagic;
            case "武器火焰": return EquipType.WeaponFlame;
            case "头部防具": return EquipType.ArmorHead;
            case "胸部防具": return EquipType.ArmorChest;
            case "腿部防具": return EquipType.ArmorLeg;
            case "足部防具": return EquipType.ArmorFoot;
            case "挂饰": return EquipType.Ornament;
            default: System.out.println("未知装备类型！");
        }
        return null;
    }

    static EquipRarity str2Rarity(String rarity) {
        switch (rarity) {
            case "平凡": return EquipRarity.Normal;
            case "稀有": return EquipRarity.Rare;
            case "珍贵": return EquipRarity.Precious;
            case "典藏": return EquipRarity.Epic;
            case "传说": return EquipRarity.Legendary;
            default: System.out.println("未知稀有度！");
        }
        return null;
    }

    public static void loadCharacterData() throws IOException {
        JSONObject growth = loadJson("data/character_growth.json");
        JSONObject characterStatic = growth.getJSONObject("0");
        CharacterGrowth.pr = characterStatic.getInteger("pr");
        CharacterGrowth.mr = characterStatic.getInteger("mr");
        CharacterGrowth.fr = characterStatic.getInteger("fr");
        CharacterGrowth.acc = characterStatic.getInteger("acc");
        CharacterGrowth.eva = characterStatic.getInteger("eva");
        CharacterGrowth.cr = characterStatic.getFloat("cr");
        CharacterGrowth.cdr = characterStatic.getFloat("cdr");

        // 加载每级角色数据
        JSONObject characterLevel;
        cgMap = new HashMap<>();
        for (int i = 1; i <= CharacterLevel; i++) {
            characterLevel = growth.getJSONObject(Integer.toString(i));
            if (characterLevel != null) {
                cgMap.put(i, new CharacterGrowth(
                        characterLevel.getInteger("req_exp"),
                        characterLevel.getInteger("hp"),
                        characterLevel.getInteger("atk"),
                        characterLevel.getInteger("def")
                ));
            }
        }
    }

    /* 加载所有装备数据 */
    public static void loadEquipData() throws IOException {
        JSONObject equips = loadJson("data/equip_growth.json");
        egMap = new HashMap<>();
        for (int i = 1; i <= Equipments; i++) {
            JSONObject equip = equips.getJSONObject(Integer.toString(i));
            if (equip == null) {
                continue;
            }

            JSONObject equipLevels = equip.getJSONObject("growth");
            EquipGrowth eg = new EquipGrowth();
            // 基础信息
            eg.equipment = new Equipment(
                    i,
                    i,
                    0,
                    equip.getString("name"),
                    str2Type(equip.getString("type")),
                    str2Rarity(equip.getString("rarity")),
                    equip.getString("desc")
            );
            eg.eaMap = new HashMap<>();
            // 成长数值
            switch (eg.equipment.getType()){
                case WeaponPhysic:
                case WeaponMagic:
                case WeaponFlame: {
                    for (int j=1; j<=EquipLevel; j++) {
                        JSONObject equipLevel = equipLevels.getJSONObject(Integer.toString(j));
                        if (equipLevel != null) {
                            eg.eaMap.put(j, new WeaponAttr(
                                    equipLevel.getInteger("req_exp"),
                                    equipLevel.getInteger("atk"),
                                    equipLevel.getInteger("acc"),
                                    equipLevel.getFloat("cr"),
                                    equipLevel.getFloat("cdr")
                            ));
                        }
                    }
                    break;
                }
                case ArmorHead:
                case ArmorChest:
                case ArmorLeg:
                case ArmorFoot: {
                    for (int j=1; j<=EquipLevel; j++) {
                        JSONObject equipLevel = equipLevels.getJSONObject(Integer.toString(j));
                        if (equipLevel != null) {
                            eg.eaMap.put(j, new ArmorAttr(
                                    equipLevel.getInteger("req_exp"),
                                    equipLevel.getInteger("hp"),
                                    equipLevel.getInteger("def"),
                                    equipLevel.getInteger("pr"),
                                    equipLevel.getInteger("mr"),
                                    equipLevel.getInteger("fr"),
                                    equipLevel.getInteger("eva")
                            ));
                        }
                    }
                    break;
                }
                case Ornament: {
                    for (int j=1; j<=EquipLevel; j++) {
                        JSONObject equipLevel = equipLevels.getJSONObject(Integer.toString(j));
                        if (equipLevel != null) {
                            eg.eaMap.put(j, new OrnamentAttr(
                                    equipLevel.getInteger("req_exp"),
                                    equipLevel.getInteger("hp"),
                                    equipLevel.getInteger("eva"),
                                    equipLevel.getFloat("cr"),
                                    equipLevel.getFloat("cdr")
                            ));
                        }
                    }
                    break;
                }
                default: System.out.println("未知装备类型！");
            }
            egMap.put(i, eg);
        }
    }

    /* 加载卡池数据 */
    public static void loadBannerData() throws IOException {
        JSONObject bs = loadJson("data/banners.json");
        Banner banner = new Banner();
        // 加载所有卡池
        for (int i=1; i<=BannerCount; i++){
            JSONObject b = bs.getJSONObject(Integer.toString(i));
            banner.setBannerId(b.getInteger("id"));
            banner.setBannerName(b.getString("name"));
            banner.setStartTime(b.getInteger("start_time"));
            banner.setEndTime(b.getInteger("end_time"));
            // 加载概率
            JSONObject rates = b.getJSONObject("rates");
            // 使用LinkedHashMap以便在抽取武器计算概率时有序
            Map<Integer, Integer> Rates = new LinkedHashMap<>();
            for (String key: rates.keySet()) {
                Rates.put(Integer.parseInt(key), rates.getInteger(key));
            }
            banner.setRates(Rates);
        }
        banners = banner;
    }

    /* 根据查询到的用户装备数据返回装备对象（即装备所有数据） */
    public static Equipment getEquipment(long eid, int tid, int level, int exp){
        // 查询装备
        EquipGrowth eg = egMap.get(tid);
        EquipType et = eg.equipment.getType();
        Equipment tl = eg.equipment;
        switch (et){
            case WeaponPhysic:
            case WeaponMagic:
            case WeaponFlame:
                // 查询等级
                WeaponAttr wa = (WeaponAttr) eg.eaMap.get(level);
                return new WeaponEquip(
                    eid,
                    tid,
                    level,
                    exp,
                    tl.getName(),
                    et,
                    tl.getRarity(),
                    tl.getDescription(),
                    wa.getAtk(),
                    wa.getAcc(),
                    wa.getCr(),
                    wa.getCdr()
                );
            case ArmorHead:
            case ArmorChest:
            case ArmorLeg:
            case ArmorFoot:
                ArmorAttr aa = (ArmorAttr) eg.eaMap.get(level);
                return new ArmorEquip(
                        eid,
                        tid,
                        level,
                        exp,
                        tl.getName(),
                        et,
                        tl.getRarity(),
                        tl.getDescription(),
                        aa.getHp(),
                        aa.getDef(),
                        aa.getPr(),
                        aa.getMr(),
                        aa.getFr(),
                        aa.getEva()
                );
            case Ornament:
                OrnamentAttr oa = (OrnamentAttr) eg.eaMap.get(level);
                return new OrnamentEquip(
                        eid,
                        tid,
                        level,
                        exp,
                        tl.getName(),
                        et,
                        tl.getRarity(),
                        tl.getDescription(),
                        oa.getHp(),
                        oa.getEva(),
                        oa.getCr(),
                        oa.getCdr()
                );
            default: System.out.println("EquipmentTypeError");
        }
        return null;
    }

    public static Equipment getEquipment(Equipment e){
        return getEquipment(
                e.getEid(),
                e.getId(),
                e.getLevel(),
                e.getExp()
        );
    }


    /* 返回装备基本信息 */
    public static Equipment getEquipInfo(int tid){
        return egMap.get(tid).equipment;
    }

}