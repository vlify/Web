package com.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/*
* 1 实例化                      构造器
* 2 初始化                      init
* 3 处理业务 , 接受业务请求       service
* 4 资源释放,销毁                destroy
*
* servlet 在 tomcat 中为单例模式
* Servlet 的成员变量在多个线程栈中是共享的
* 不建议在 servlet 方法中修改成员变量 , 会引发线程安全问题
* */
public class ServletLifeCycle extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    }
}
