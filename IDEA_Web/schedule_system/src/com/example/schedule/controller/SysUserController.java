package com.example.schedule.controller;

import com.example.schedule.pojo.SysUser;
import com.example.schedule.service.SysUserService;
import com.example.schedule.service.impl.SysUserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebServlet("/user")
public class SysUserController extends BaseController {
    private final SysUserService userService = new SysUserServiceImpl();
    protected void register(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String userPwd = request.getParameter("userPwd");
        SysUser sysUser = new SysUser(null, username, userPwd);
        int rows = userService.register(sysUser);
        if (rows > 0) {
            response.sendRedirect("registerSuccess.html");
        }else  {
            response.sendRedirect("RegisterFail.html");
        }
    }
    protected void login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取用户名和密码
        String username = request.getParameter("username");
        String userPwd = request.getParameter("userPwd");

        SysUser sysUser = userService.findByUsername(username);
        // 判断用户名是否存在
        if(sysUser==null){
            response.sendRedirect("LoginUsernameError.html");
        }else if (!userPwd.equals(sysUser.getUserPwd())) {
            //判断密码是否正确
            response.sendRedirect("LoginPwdError.html");
        }else  {
            request.getSession().setAttribute("sysUser", sysUser);
        }
    }
}
