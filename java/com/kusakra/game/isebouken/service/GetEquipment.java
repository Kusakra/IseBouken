package com.kusakra.game.isebouken.service;

import com.kusakra.game.isebouken.dao.UserDAO;
import com.kusakra.game.isebouken.model.User;
import com.kusakra.game.isebouken.util.GameDateLoader;
import com.kusakra.game.isebouken.util.ItemManager;
import com.kusakra.game.isebouken.util.Random;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author KUSA
 */
public class GetEquipment {
    public static void addEquipment (User user, int tid) throws SQLException {
        user.getEquipments().add(GameDateLoader.getEquipment(Random.getEquipId(), tid, 1, 0));
        UserDAO.addEquipment(user, user.getEquipments().getLast());
    }

    public static List<Integer> rollEquipment(User user, int id, int times) throws SQLException {
        int allWeight = 0;
        List<Integer> items = new ArrayList<>();
        Map<Integer, Integer> rates = GameDateLoader.banners.getRates();
        // 获取所有权重
        for (int weight: rates.values()) {
            allWeight += weight;
        }
        // 抽取装备
        for (int i = 0; i < times; i++) {
            boolean isBreak = false;
            // 随机数
            int weight = Random.getRandomInt(allWeight);
            int chase = 0, itemId = -1, itemPre = -1;
            // 抽取
            for (Map.Entry<Integer, Integer> entry: rates.entrySet()) {
                itemId = itemPre;
                itemPre = entry.getKey();

                if (chase < weight) {
                    chase += entry.getValue();
                }
                else {
                    isBreak = true;
                    break;
                }
            }
            // 完全遍历，说明抽中最后一个
            if (!isBreak) {
                itemId = itemPre;
            }
            items.add(itemId);
            addEquipment(user, itemId);
        }
        return items;
    }
}
