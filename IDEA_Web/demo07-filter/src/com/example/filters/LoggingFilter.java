package com.example.filters;
/*
*  日志过滤器,记录请求历史
*
*  流程
*   1 实现 Filter 接口
*   2 重写过滤方法
*   3 配置过滤器 web.xml 或注解配置
*
*
* */


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LoggingFilter implements Filter {

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    /*
    *  过滤请求和响应的方法
    *   1 请求到达目标资源之前,先经过该方法
    *   2 该方法有能力控制请求是否通行
    *   3 请求到达目标资源后,响应之前,还会经过该方法
    * */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        /*
        * 1 请求到达目标资源之前的功能
        *       是否登录
        *       是否授权
        *       ....
        *
        * 2 放行代码
        *
        * 3 响应之前的功能代码
        * */

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        long t1 = System.currentTimeMillis();

        //请求到达目标资源之前的功能
        String requestURI = request.getRequestURI();
        String datetime = sdf.format(new Date());
        System.out.println(requestURI + "在" + datetime + "被访问了");

        // 放行代码
        filterChain.doFilter(servletRequest, servletResponse);
        // 响应之前的功能代码
        long t2 = System.currentTimeMillis();
        System.out.println(requestURI + "在" + datetime + "请求耗时"+ (t2-t1) + "毫秒");
        }
}
