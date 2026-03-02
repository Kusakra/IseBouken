package com.kusakra.game.isebouken.servlet;

import java.io.IOException;
import java.sql.SQLException;
import javax.sql.DataSource;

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
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String userid = req.getParameter("userid");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        HttpSession session = req.getSession();
        resp.setContentType("text/html;charset=UTF-8");

        try {
            // 注册
            if (!UserDAO.register(userid, username, password)) {
                session.setAttribute("userid", userid);
                session.setAttribute("nickname", username);
                session.setAttribute("password", password);
                req.setAttribute("errMsg", "用户名已存在！");
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            }

            //成功
            User user;
            String name = UserDAO.login(userid, password);
            if (name != null) {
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
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

