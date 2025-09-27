package com.bdqn.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//Target：自定义注解  ElementType.METHOD 表示该注解只能用于方法上
//Retention 注解保留时间 RetentionPolicy.RUNTIME 表示该注解在运行时保留并记录下来
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Log {
}
