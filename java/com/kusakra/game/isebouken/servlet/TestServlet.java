package com.kusakra.game.isebouken.servlet;

import com.kusakra.game.isebouken.service.GetEquipment;
import com.kusakra.game.isebouken.util.GameDateLoader;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * @author KUSA
 */
@WebServlet("/index")
public class TestServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        //GetEquipment.rollEquipment(null, 209, 10);
    }
}
