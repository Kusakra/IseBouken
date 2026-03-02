package com.kusakra.game.isebouken.servlet;

import com.google.gson.Gson;
import com.kusakra.game.isebouken.dao.UserDAO;
import com.kusakra.game.isebouken.model.Equipment;
import com.kusakra.game.isebouken.model.Response;
import com.kusakra.game.isebouken.model.User;
import com.kusakra.game.isebouken.service.GetEquipment;
import com.kusakra.game.isebouken.util.GameDateLoader;
import com.kusakra.game.isebouken.util.ItemManager;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

/**
 * @author KUSA
 */
@WebServlet("/gacha")
public class GachaServlet extends HttpServlet {
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        boolean isTen = req.getParameter("times").equals("10");
        int bannerId = Integer.parseInt(req.getParameter("btnId"));
        int length = 0;
        // 装备ID列表
        List<Integer> equips = null;
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        // 抽取装备
        if(isTen){
            if (ItemManager.rollEquipment(user, 10)) {
                try {
                    equips = GetEquipment.rollEquipment(user ,bannerId, 10);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                length = 10;
            }
        }
        else {
            if (ItemManager.rollEquipment(user, 1)) {
                try {
                    equips = GetEquipment.rollEquipment(user, bannerId, 1);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                length = 1;
            }
        }
        resp.setContentType("application/json; charset=UTF-8");
        // 钻石不足
        if (equips == null) {
            Gson gson = new Gson();
            String json = gson.toJson(new Response("error", "diamond_not_enough"));
            PrintWriter out = resp.getWriter();
            out.write(json);
            out.flush();
            out.close();
            return;
        }
        // 查询装备数据
        Equipment[] e = new Equipment[length];
        for (int i=0; i<length; i++) {
            e[i] = GameDateLoader.getEquipInfo(equips.get(i));
        }
        // 写入装备数据
        Gson gson = new Gson();
        String json = gson.toJson(e);
        PrintWriter out = resp.getWriter();
        out.write(json);
        out.flush();
        out.close();
    }
}
