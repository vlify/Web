package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/serB")
public class servletB extends HttpServlet {
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 获取请求中的 cookie
        Cookie [] cookies = req.getCookies();
        // 请求中多个 cookie 会进入数组 若请求中无 cookie 则列表为 null
        if (null != cookies) for (Cookie cookie : cookies)
            System.out.println(cookie.getName() + ":" + cookie.getValue());
    }
}
