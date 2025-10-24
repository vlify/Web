package com.example.spring6.autowired.service;

import com.example.spring6.autowired.dao.UserDao;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    // 当一个接口出现多个实现类时,需要额外加入@Qualifier 注解精确指定注入类名称
    private final UserDao userDaoImpl;

    public UserServiceImpl(@Qualifier("userRedisDaoImpl") UserDao userDaoImpl) {
        this.userDaoImpl = userDaoImpl;
    }

    @Override
    public void add() {
        System.out.println("Service add is running");
        userDaoImpl.add();
    }



}
