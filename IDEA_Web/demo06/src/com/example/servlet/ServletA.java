package com.example.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/*
*
*  请求域一般放置本次业务有关的数据,如: 查询到的所有的部门信息
*  会话域一般放置本次会话的客户端有关的数据, 如: 当前客户端登录的用户
*  应用域一般存放本程序有关的数据, 如: Spring架构的IOC容器
*
* */

@WebServlet("/sa")
public class ServletA extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //TODO: 向请求域存放数据
        req.setAttribute("request","requestMessage");

        //TODO: 向会话域存放数据
        HttpSession session = req.getSession();
        session.setAttribute("session","sessionMessage");

        //TODO: 向应用域存放数据
        ServletContext application = getServletContext();
        application.setAttribute("application","applicationMessage");

        System.out.println("数据存放完毕");
        //TODO: 请求转发
        req.getRequestDispatcher("sb").forward(req,resp);
        System.out.println("请求转发完毕");

        //TODO: 重定向

    }
}
