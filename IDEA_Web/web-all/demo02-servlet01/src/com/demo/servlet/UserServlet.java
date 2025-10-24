package com.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/*
* servlet开发流程
* 1 创建javaWeb项目,同时添加tomcat依赖
* 2 重写service方法,service(HttpServletRequest req, HttpServletResponse resp)
* 3 在service中定义业务处理代码
* 4 在web.xml中,配置servlet对应的请求映射路径
*
* 1 servlet-api 编码时自动导入，由服务软件Tomcat提供 无需手动导入
* 2 Content-Type 响应头问题
*   MIME类型响应头用于告诉客户端响应的静态数据是什么类型
* */
public class UserServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1 从 request 对象中获取请求中的任何必要信息
        String username=req.getParameter("userName"); //根据参数名获取参数值 只要是以键值对形式的都可以获取
        // 2 处理业务代码
        String info="Yes";
        if("admin".equals(username)){
            info="No";
        }
        // 3 将相应的数据放入 response
        // 设置Content-type
        resp.setContentType("text/html;charset=utf-8");
        PrintWriter pw=resp.getWriter(); //该方法返回一个响应体中打印字符串的打印流
        pw.write(info);
    }
}
