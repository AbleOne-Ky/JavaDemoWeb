package com.bdqn.service;

import com.bdqn.pojo.EmpQueryParam;
import com.bdqn.pojo.PageResult;
import com.bdqn.pojo.Student;

import java.util.List;

public interface StudentService {

    PageResult<Student> getStudent(EmpQueryParam studentQueryParam);

    void addStudent(Student student);

    void deleteStudent(List<Integer> ids);

    void updateStudent(Student student);

    Student getStuById(Integer id);
}
