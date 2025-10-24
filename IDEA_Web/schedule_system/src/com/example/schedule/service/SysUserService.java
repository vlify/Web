package com.example.schedule.service;

import com.example.schedule.pojo.SysUser;

/*
 *  该接口定义sys_user表格为核心的业务处理功能
 */
public interface SysUserService {
    int register(SysUser sysUser);

    SysUser findByUsername(String username);
}
