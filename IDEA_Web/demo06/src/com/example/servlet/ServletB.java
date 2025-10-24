package com.example.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/sb")
public class ServletB extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        //TODO: 向请求域获取数据
        Object reqMessage = (String)req.getAttribute("request");
        System.out.println("请求域:"+reqMessage);

        //TODO: 向会话域获取数据
        HttpSession session = req.getSession();
        String sessionMessage = (String)session.getAttribute("session");
        System.out.println("会话域"+sessionMessage);

        //TODO: 向应用域存放数据
        ServletContext application = getServletContext();
        String appMessage = (String)application.getAttribute("application");
        System.out.println("应用域:"+ appMessage);
        System.out.println();
    }
}
