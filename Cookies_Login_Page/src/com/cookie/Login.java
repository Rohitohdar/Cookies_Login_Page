package com.cookie;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Login")
public class Login extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("em");
        String pass = req.getParameter("ps");

        Cookie ck1 = new Cookie("em",email);
        Cookie ck2 = new Cookie("ps",pass);
        resp.addCookie(ck1);
        resp.addCookie(ck2);
        resp.sendRedirect("profile");


    }
}
