package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/serA")
public class servletA extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //创建cookie
        Cookie cookie1 = new Cookie("nameA", "valueA");
        // 设置 cookie 持久时长
        cookie1.setMaxAge(3600);
        // 指定 cookie 路径
        cookie1.setPath("/demo05/serB");
        Cookie cookie2 = new Cookie("nameB", "valueB");
        resp.addCookie(cookie1);
        resp.addCookie(cookie2);

        /*
        *  cookie 分为 会话级 cookie 和 持久级 cookie
        *   会话级cookie 保存在内存中,随着浏览器的关闭而释放
        *   持久级 cookie 保存在硬盘中,存在时间根据服务器端限定的时间管控
        *   不受浏览器影响,到达预设时间将会自动释放
        *
        *
        * */
    }
}
