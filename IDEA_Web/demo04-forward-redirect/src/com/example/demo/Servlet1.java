package com.example.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/s1")
public class Servlet1 extends HttpServlet {
    /*
     * 1 重定向是通过HttpServletResponse对象实现
     * 2 重定向是客户端在服务端的提示下的行为
     * 3 客户端在重定向中至少发送了两个请求
     * 4 后端会出现多个Request对象,此时请求中产生的参数无法进行传递
     * 5 目标资源可以是静态,动态甚至是外部资源,但唯独不可以是WEB-INF中的保护资源
     *
     *
     * 业面跳转实现优先使用响应重定向
     *
     */
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("servlet1 已经执行");
        //响应重定向   设置响应状态码302 设置 location 响应头
        resp.sendRedirect("s2");

    }
}
