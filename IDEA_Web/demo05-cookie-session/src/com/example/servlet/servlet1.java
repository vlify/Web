package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/s1")
public class servlet1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 接受请求中的 username 参数
        String name = req.getParameter("name");

        // 获得 session 对象
        HttpSession session = req.getSession();
        // 判断是否有 cookie JSESSIONID 值
        //      若没有,则创建一个 session 并返回,向 response 对象存放一个 JSESSIONID
        //      若存在,则根据 JSESSIONID 寻找对应 session 对象
        //              找到了就返回对应的 session 对象
        //              没找到就创建一个 session 并返回, response 对象存放 JSESSIONID
        System.out.println(session.getId());
        System.out.println(session.isNew());

        // 将 username 存入 session
        session.setAttribute("name", name);

        // 响应信息
        resp.setContentType("text/html;charset=utf-8");
        resp.getWriter().write("成功");

    }

}
