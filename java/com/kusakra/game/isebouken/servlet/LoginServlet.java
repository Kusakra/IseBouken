package com.kusakra.game.isebouken.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Objects;

import com.kusakra.game.isebouken.dao.UserDAO;
import com.kusakra.game.isebouken.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * @author KUSA
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) {
        if (Objects.equals(req.getParameter("logout"), "true")) {
            req.getSession().invalidate();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        req.setAttribute("errMsg", "");

        String userid = req.getParameter("userid");
        String password = req.getParameter("password");
        String name = null;
        HttpSession session = req.getSession();
        User user;
        // 验证用户信息
        try {
            name = UserDAO.login(userid, password);
        } catch (SQLException e) {
            req.setAttribute("errMsg", e.getMessage());
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }

        // 登录成功
        if (name != null){
            try {
                // 获取角色信息
                user = UserDAO.getUserInfo(userid, name);
                // 成功获取用户信息
                if (user != null){
                    // 加载用户数据
                    UserDAO.getItemInfo(user);
                    UserDAO.getEquipInfo(user);
                    session.setAttribute("user", user);
                    resp.sendRedirect("main.jsp");
                }
                // 未获取到角色信息（在服务器上未创建角色，通常注册时一并创建）
            } catch (SQLException e) {
                req.setAttribute("errMsg", e.getMessage());
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            }
        }
        // 登录失败
        else {
            session.setAttribute("userid", userid);
            session.setAttribute("password", password);
            req.setAttribute("errMsg", "用户名或密码错误！");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}
