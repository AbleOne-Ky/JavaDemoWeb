package com.bdqn.service;

import com.bdqn.pojo.Emp;
import com.bdqn.pojo.EmpQueryParam;
import com.bdqn.pojo.LoginInfo;
import com.bdqn.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {


    PageResult<Emp> getEmp(EmpQueryParam empQueryParam);

    void addEmp(Emp emp);

    void deleteEmp(List<Integer> ids);


    Emp getEmpById(Integer id);

    void updateEmp(Emp emp);

    List<Emp> getEmpList();

    LoginInfo getLogin(Emp emp);
}
