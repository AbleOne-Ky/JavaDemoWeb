package com.bdqn.service;

import com.bdqn.pojo.*;

import java.util.List;

public interface ClazzService {
    PageResult<Clazz> getClazz(EmpQueryParam clazzQueryParam);

    void addClazz(Clazz clazz);

    Clazz getClazzById(Integer id);

    void updateClazz(Clazz clazz);

    void deleteClazz(Integer id);


    List<Clazz> getClazzList();
}
