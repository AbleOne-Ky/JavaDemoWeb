package com.bdqn.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 分页封装类
 */
@Data
@NoArgsConstructor  //无参方法注解
@AllArgsConstructor //有参方法注解
public class PageResult<T> {

    private Long total;//总记录数
    private List<T> rows;//当前页
}
