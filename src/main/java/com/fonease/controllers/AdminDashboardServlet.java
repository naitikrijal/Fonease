package com.fonease.controllers;

import com.fonease.service.PhoneService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        PhoneService ps = new PhoneService();
        req.setAttribute("phones", ps.getAllPhones());

        req.getRequestDispatcher("/WEB-INF/pages/admin/dashboard.jsp")
           .forward(req, res);
    }
}