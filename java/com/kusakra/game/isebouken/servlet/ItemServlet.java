package com.kusakra.game.isebouken.servlet;

import com.google.gson.Gson;
import com.kusakra.game.isebouken.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * @author KUSA
 */
@WebServlet("/item")
public class ItemServlet extends HttpServlet {
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession();
        resp.setContentType("application/json; charset=UTF-8");
        Gson gson = new Gson();
        String item = gson.toJson(((User)session.getAttribute("user")).getItem());
        PrintWriter out = resp.getWriter();
        out.write(item);
        out.flush();
        out.close();
    }
}
