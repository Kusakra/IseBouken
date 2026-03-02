package com.kusakra.game.isebouken.servlet;

import com.google.gson.Gson;
import com.kusakra.game.isebouken.dao.UserDAO;
import com.kusakra.game.isebouken.model.*;
import com.kusakra.game.isebouken.service.UpgradeEquipment;
import com.kusakra.game.isebouken.util.EquipManager;
import com.kusakra.game.isebouken.util.GameDateLoader;
import com.kusakra.game.isebouken.util.ItemManager;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.Objects;

/**
 * @author KUSA
 */
@WebServlet("/Equip")
public class EquipServlet extends HttpServlet {
    static class Data{
        Equipment equip;
        int nextExp;
        boolean isMax;

        public Data(Equipment curEquip, int nextExp, boolean isMax) {
            this.equip = curEquip;
            this.nextExp = nextExp;
            this.isMax = isMax;
        }
    }
    @Override
    // 仅获取装备信息
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. 获取传来的装备ID
        String idStr = req.getParameter("eid");
        long eid = Long.parseLong(idStr);

        // 2. 查询装备信息
        HttpSession session = req.getSession();
        Equipment curEquip = EquipManager.getEquip((User)session.getAttribute("user"), eid);
        Equipment nextEquip = EquipManager.calculateExp(curEquip, 0);
        int nextExp = EquipManager.nextExp(nextEquip);

        // 3. 存入 request
        req.setAttribute("equip", curEquip);
        req.setAttribute("nextEquip", nextEquip);
        req.setAttribute("nextExp", nextExp);

        // 4. 转发到 JSP 显示详情
        req.getRequestDispatcher("equip_detail.jsp").forward(req, resp);
    }



    @Override
    // 获取升级预览并处理升级请求
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. 获取传来的装备ID
        String idStr = req.getParameter("eid");
        long eid = Long.parseLong(idStr);
        HttpSession session = req.getSession();
        User user = (User)session.getAttribute("user");
        Equipment curEquip = EquipManager.getEquip(user, eid);

        int exp = 0;
        String materialA = req.getParameter("mtA");
        String materialB = req.getParameter("mtB");
        String materialC = req.getParameter("mtC");
        int mtA = 0, mtB = 0, mtC = 0;
        if (materialA != null && materialB != null && materialC != null) {
            mtA = Integer.parseInt(materialA);
            mtB = Integer.parseInt(materialB);
            mtC = Integer.parseInt(materialC);
            exp = ItemManager.calcExp(mtA, mtB, mtC);
        }

        // fetch方法获取，以json返回升级预览
        if (Objects.equals(req.getParameter("isFetch"), "true")) {
            Equipment nextEquip = EquipManager.calculateExp(curEquip, exp);
            int nextExp = EquipManager.nextExp(nextEquip);

            Gson gson = new Gson();
            String json = gson.toJson(new Data(nextEquip, nextExp, GameDateLoader.isMaxEquipLevel(nextEquip.getLevel())));
            PrintWriter out = resp.getWriter();
            out.write(json);
            out.flush();
        }
        // 不是fetch，用作升级请求
        else {
            try {
                UserDAO.updateEquipInfo(user, UpgradeEquipment.upgradeEquip(user, curEquip, mtA, mtB, mtC));
                UserDAO.updateItemInfo(user);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
