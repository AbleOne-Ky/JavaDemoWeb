package com.bdqn.service;


import com.bdqn.pojo.Dept;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface DeptService {

    List<Dept> getDept();

    Integer deleteDept(Integer id);

    Integer updateDept(Dept dept);

    Integer addDept(Dept dept);

    Dept getDeptById(Integer id);
}
