package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/s2")
public class servlet2 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // TODO:获得 session 对象
        HttpSession session = req.getSession();
        System.out.println(session.getId());
        System.out.println(session.isNew());
        // TODO:读取 session 中存储的用户名
        String name = (String) session.getAttribute("name");
        System.out.println("servlet2 got username:" + name);


    }
}
