package com.fonease.controllers;

import com.fonease.model.User;
import com.fonease.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (name == null) {
            req.setAttribute("error", "Name is required.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
            return;
        }

        if (email == null) {
            req.setAttribute("error", "Email is required.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
            return;
        }

        if (password == null) {
            req.setAttribute("error", "Password is required.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
            return;
        }

        if (name.isEmpty()) {
            req.setAttribute("error", "Name cannot be empty.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
            return;
        }

        if (email.isEmpty()) {
            req.setAttribute("error", "Email cannot be empty.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
            return;
        }

        if (password.isEmpty()) {
            req.setAttribute("error", "Password cannot be empty.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
            return;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        boolean registered = userService.register(user);

        if (registered) {
            res.sendRedirect(req.getContextPath() + "/login");
        } else {
            req.setAttribute("error", "Registration failed. Email may already exist.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
        }
    }
}