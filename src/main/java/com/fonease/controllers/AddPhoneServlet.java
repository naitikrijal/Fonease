package com.fonease.controllers;

import com.fonease.model.Phone;
import com.fonease.service.PhoneService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/add")
public class AddPhoneServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Phone p = new Phone();
        p.setName(req.getParameter("name"));
        p.setBrand(req.getParameter("brand"));
        p.setPrice(Double.parseDouble(req.getParameter("price")));
        p.setDescription(req.getParameter("description"));
        p.setStock(Integer.parseInt(req.getParameter("stock")));

        new PhoneService().addPhone(p);

        res.sendRedirect(req.getContextPath() + "/admin/dashboard");
    }
}