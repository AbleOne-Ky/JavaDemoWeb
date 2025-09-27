package com.bdqn.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

//条件查询
@Data
public class EmpQueryParam {

    private Integer page=1;
    private Integer pageSize;
    private String name;
    private Integer gender;
    private Integer degree;
    private Integer clazzId;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private  LocalDate begin;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private  LocalDate end;
}
