package com.kusakra.game.isebouken.servlet;

import com.kusakra.game.isebouken.dao.UserDAO;
import com.kusakra.game.isebouken.model.Item;
import com.kusakra.game.isebouken.model.User;
import com.kusakra.game.isebouken.service.SortEquipment;
import com.kusakra.game.isebouken.util.ItemManager;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

/**
 * @author KUSA
 */
@WebServlet("/main")
public class MainServlet extends HttpServlet {
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession();
        User user = (User)session.getAttribute("user");

        if (req.getParameter("btnId").equals("addDiamond")){
            ItemManager.addDiamond(user, Integer.parseInt(req.getParameter("quantity")));
            resp.setContentType("application/json; charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.write(
                    "{\"coin\":" + user.getItem().getCoin() +
                    ",\"diamond\":" + user.getItem().getDiamond() + "}"
            );
            out.flush();
            out.close();
        }
        else if (req.getParameter("btnId").equals("addMaterial")){
            ItemManager.addMaterialA(user, 10);
            ItemManager.addMaterialB(user, 10);
            ItemManager.addMaterialC(user, 10);
            resp.setContentType("application/json; charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.write(
                    "{\"materialA\":" + user.getItem().getMaterialA() +
                    ",\"materialB\":" + user.getItem().getMaterialB() +
                    ",\"materialC\":" + user.getItem().getMaterialC() + "}"
            );
            out.flush();
            out.close();
        }
        else if (req.getParameter("btnId").equals("requireEquips")){
            String result;
            switch (req.getParameter("type")) {
                case "head": result = SortEquipment.sortEquipment(user, "head"); break;
                case "chest": result = SortEquipment.sortEquipment(user, "chest"); break;
                case "leg": result = SortEquipment.sortEquipment(user, "leg"); break;
                case "foot": result = SortEquipment.sortEquipment(user, "foot"); break;
                case "weapon": result = SortEquipment.sortEquipment(user, "weapon"); break;
                case "ornament": result = SortEquipment.sortEquipment(user, "ornament"); break;
                default: result = "";
            }
            PrintWriter out = resp.getWriter();
            out.write(result);
            out.flush();
            out.close();
        }

        // 更新数据
        try {
            UserDAO.updateItemInfo(user);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}