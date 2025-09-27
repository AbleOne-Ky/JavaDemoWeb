package com.bdqn.service;

import com.bdqn.mapper.StudentMapper;
import com.bdqn.pojo.EmpQueryParam;
import com.bdqn.pojo.PageResult;
import com.bdqn.pojo.Student;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult<Student> getStudent(EmpQueryParam studentQueryParam) {
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());
        List<Student> rows = studentMapper.getStudent(studentQueryParam);
        Page<Student> p=(Page<Student>) rows;
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    @Override
    public void addStudent(Student student) {
        studentMapper.addStudent(student);
    }

    @Override
    public void deleteStudent(List<Integer> ids) {
        studentMapper.deleteStudent(ids);
    }

    @Override
    public void updateStudent(Student student) {
        studentMapper.updateStudent(student);
    }

    @Override
    public Student getStuById(Integer id) {
        return studentMapper.getStudentByid(id);
    }
}
