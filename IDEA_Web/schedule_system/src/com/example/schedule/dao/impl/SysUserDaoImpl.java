package com.example.schedule.dao.impl;

import com.example.schedule.dao.SysUserDao;
import com.example.schedule.pojo.SysUser;

public class SysUserDaoImpl implements SysUserDao {
    @Override
    public int addSysUser(SysUser sysUser) {
        String sql = "insert into sys_user (username, userPwd) values (DEFAULT,?,?)";
        return 0;
    }

    @Override
    public void findByUsername(String username) {
        String sql = "select uid,username,user_pwd from sys_user where username = ?";
    }
}
