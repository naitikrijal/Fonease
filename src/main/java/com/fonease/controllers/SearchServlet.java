package com.fonease.controllers;

import com.fonease.service.PhoneService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String query = req.getParameter("query");

        PhoneService ps = new PhoneService();
        req.setAttribute("phones", ps.searchPhones(query));

        req.getRequestDispatcher("/WEB-INF/pages/user/home.jsp")
           .forward(req, res);
    }
}