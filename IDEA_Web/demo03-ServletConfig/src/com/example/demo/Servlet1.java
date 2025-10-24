package com.example.demo;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

//当代开发已经取代了写web.xml配置方法来设置init-param
//使用WebServlet和WebInitParam注解设置
@WebServlet(
        urlPatterns = "/s1",
        initParams = {
                @WebInitParam(
                        name = "KeyA",
                        value = "ValueA"
                ),
                @WebInitParam(
                        name="KeyB",
                        value = "valueB"
                )
        }
)
public class Servlet1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ServletConfig servletConfig = this.getServletConfig();
        System.out.println("keyA:" + servletConfig.getInitParameter("keyA"));
    }
}
