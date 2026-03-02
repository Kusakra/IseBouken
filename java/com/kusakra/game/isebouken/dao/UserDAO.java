package com.kusakra.game.isebouken.dao;

import com.kusakra.game.isebouken.model.Equipment;
import com.kusakra.game.isebouken.model.Item;
import com.kusakra.game.isebouken.model.User;
import com.kusakra.game.isebouken.util.DBUtil;
import com.kusakra.game.isebouken.util.GameDateLoader;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 * @author KUSA
 */
public class UserDAO {

    /* 登录成功返回角色名称 */
    public static String login(String id, String password) throws SQLException {
        String sql = "select Aname from Accounts where Aid= ? and Apassword= ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("Aname");
                }
            }
        }
        return null;
    }

    public static boolean register(String id, String name, String password) throws SQLException {
        Connection conn = DBUtil.getConnection();

        // 创建账号
        String sql = "select newAccount(?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, id);
        ps.setString(2, name);
        ps.setString(3, password);
        try {
            ps.execute();
        }
        catch (SQLException e) {
            return false;
        }

        // 创建角色
        sql = "select newCharacter(?, '本地主机', ?)";
        ps = conn.prepareStatement(sql);
        ps.setString(1, id);
        ps.setString(2, name);
        ps.execute();
        //关闭连接
        DBUtil.close(conn, ps, null);
        return true;
    }


    /* 根据Aid获取角色信息 */
    public static User getUserInfo(String id, String aName) throws SQLException {
        String sql = "select * from Characters where Aid= ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            id,
                            aName,
                            rs.getString("Cname"),
                            rs.getInt("Cid"),
                            rs.getInt("Clevel"),
                            rs.getInt("Cexp"),
                            rs.getString("Oname")
                    );
                }
            }
        }
        return null;
    }


    public static void getItemInfo(User user) throws SQLException {
        Connection conn = DBUtil.getConnection();
        String sql = "select * from Items where Cid=" + user.getId();
        ResultSet rs = conn.prepareStatement(sql).executeQuery();
        if (rs.next()) {
            user.getItem().setItem(
                    rs.getInt("coin"),
                    rs.getInt("diamond"),
                    rs.getInt("mat_1"),
                    rs.getInt("mat_2"),
                    rs.getInt("mat_3")
            );
        }
        DBUtil.close(conn, null, rs);
    }

    /* 获取用户装备数据 */
    public static void getEquipInfo(User user) throws SQLException {
        Connection conn = DBUtil.getConnection();
        String sql = "select * from Equipments where Cid=" + user.getId();
        ResultSet rs = conn.prepareStatement(sql).executeQuery();
        while (rs.next()) {
            Equipment equipment = GameDateLoader.getEquipment(
                    rs.getLong("Eid"),
                    rs.getInt("Tid"),
                    rs.getInt("Elevel"),
                    rs.getInt("Eexp")
            );
            if (equipment != null) {
                user.addEquipment(equipment);
            }
            else {
                System.out.println("NullEquipmentError");
            }
        }
        DBUtil.close(conn, null, rs);
    }

    public static void addEquipment(User user, Equipment equip) throws SQLException {
        Connection conn = DBUtil.getConnection();
        String sql = "insert into Equipments values (?,?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setLong(1, equip.getEid());
        ps.setInt(2, user.getId());
        ps.setInt(3, equip.getId());
        ps.setInt(4, equip.getLevel());
        ps.setInt(5, equip.getExp());
        ps.executeUpdate();
        DBUtil.close(conn, ps);
    }

    public static void updateEquipInfo(User user, Equipment equip) throws SQLException {
        Connection conn = DBUtil.getConnection();
        String sql = "update Equipments set Elevel = ?, Eexp = ? where Cid = ? and Eid = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, equip.getLevel());
        ps.setInt(2, equip.getExp());
        ps.setInt(3, user.getId());
        ps.setLong(4, equip.getEid());
        ps.executeUpdate();
        DBUtil.close(conn, ps);
    }

    public static void updateItemInfo(User user) throws SQLException {
        Connection conn = DBUtil.getConnection();
        String sql = "update Items set coin = ?, diamond = ?, mat_1 = ?, mat_2 = ?, mat_3 = ? where Cid = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, user.getItem().getCoin());
        ps.setInt(2, user.getItem().getDiamond());
        ps.setInt(3, user.getItem().getMaterialA());
        ps.setInt(4, user.getItem().getMaterialB());
        ps.setInt(5, user.getItem().getMaterialC());
        ps.setInt(6, user.getId());
        ps.executeUpdate();
        DBUtil.close(conn, ps);
    }
}
