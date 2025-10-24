package com.example.demo;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/sa")
public class ServletA extends HttpServlet {
    /* 1 请求转发由HttpServletRequest实现
    *  2 请求转发是服务器行为,对客户端透明
    *  3 客户端视角来看,客户端只发送了一次请求,获取了一次响应
    *  4 客户端的url没有变化
    *  5 转发参数可以一直传递
    *  6 通过请求转发可以获取WEB-INF下的资源,这也是唯一一种请求方式
    *  7 请求转发的目标资源仅限于项目内的静态或动态资源
    *
    * */

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("ServletA 已执行");

        //请求转发
        RequestDispatcher rd = req.getRequestDispatcher("sb");
        //做出转发动作
        rd.forward(req,resp);
    }
}
