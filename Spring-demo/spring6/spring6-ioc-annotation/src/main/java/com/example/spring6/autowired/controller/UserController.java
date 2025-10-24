package com.example.spring6.autowired.controller;

import com.example.spring6.autowired.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {
    /*
     @Autowired 注解默认以类型形式搜索并并注入,即 ByType
     @Resource 注解默认 byName 注入,若并未指定 name ,则以属性名作为 name 再次搜索
     若 byName 搜寻失败时,在进行 byType 注入,byType 类型注入时,某种类型的 Bean 只能有一种
     第一种方法,直接在变量上使用注解
       @Autowired
       private UserService userService;
     第二种方法,使用注解配合setter方法进行注入
     侵入性更低,保护了类的封装性
    */

    /*
    private UserService userService;

    @Autowired
    public void setUserService(UserService userService) {
       this.userService = userService;
   }

    public UserService getUserService() {
        return userService;
    }
    *
    * */

    // 第三种方法 使用注解配合构造函数进行注入
    // 此种方法的注解可以写在整个构造函数上也可以单独写在构造方法的某个参数前
    private final UserService userService;

    // 当有参构造函数只有一个参数时,注解可以省略不写
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    public void add()
    {
        System.out.println("Controller add is running");
        userService.add();
    }
}
