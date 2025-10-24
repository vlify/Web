package com.example.spring6.test;

import com.example.spring6.User;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestUser {

    @Test
    public void test(){
        //加载 spring 配置文件 , 对象创建
        ApplicationContext context =  new ClassPathXmlApplicationContext("beans.xml");

        // 获取创建的对象
        User user = (User)context.getBean("user");
        System.out.println(user);

        // 使用对象调用方法测试
        user.add();
    }
}
