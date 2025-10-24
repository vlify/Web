package com.example.schedule.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


/*
* 1 实体类的类名应该与表格名对应
* 2 实体类的属性名应该与表格对应
* 3 每个属性必须为私有, 且必须有 getter 和 setter 方法
* 4 类必须具备无参构造器
* 5 应该实现序列化结构
* 6 应该重写类的 hashcode 与 equals 方法
* 7 可选重写 toString
*
* 以上内容可以使用 Lombok 搭配注解一键生成
* Lombok 使用步骤:
*   1 检查是否安装插件
*   2 检查是否勾选 enable annotation processer
*   3 导入Lombok的jar
* */
@AllArgsConstructor //添加全参构造
@NoArgsConstructor // 无参构造器
@Data // getter setter equals hashcode toString
public class SysUser implements Serializable {
    private Integer id;
    private String username;
    private String userPwd;

}
