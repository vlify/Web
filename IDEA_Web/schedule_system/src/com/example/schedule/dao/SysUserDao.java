package com.example.schedule.dao;

/*
* Data access Object
*   该类用于定义针对表格的CRUD操作
*   DAO层需要定义接口和实现类
*
* */

import com.example.schedule.pojo.SysUser;

public interface SysUserDao {
    int addSysUser(SysUser sysUser);

    void findByUsername(String username);
}
