package com.example.schedule.service.impl;


import com.example.schedule.dao.SysUserDao;
import com.example.schedule.dao.impl.SysUserDaoImpl;
import com.example.schedule.pojo.SysUser;
import com.example.schedule.service.SysUserService;

public class SysUserServiceImpl implements SysUserService {
    final SysUserDao userDao = new SysUserDaoImpl();
    @Override
    public int register(SysUser sysUser) {
        // 将明文密码转化为密文
        String username = sysUser.getUsername();
        String userPwd = sysUser.getUserPwd();
        // 调用DAO层的方法将sysUser信息存入数据库
       return userDao.addSysUser(sysUser);
    }
    @Override
    public SysUser findByUsername(String username) {
        userDao.findByUsername(username);
        return null;
    }

}
