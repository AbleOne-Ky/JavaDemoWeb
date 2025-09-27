package com.bdqn.mapper;


import com.bdqn.pojo.Emp;
import com.bdqn.pojo.EmpQueryParam;
import com.bdqn.pojo.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    List<Student> getStudent(EmpQueryParam studentQueryParam);

    @Options(useGeneratedKeys = true, keyProperty = "id")
    void addStudent(Student student);

    void deleteStudent(List<Integer> ids);

    void updateStudent(Student student);

    Student getStudentByid(Integer id);

    List<Map<String, Object>> getStudentDegreeData();

    List<Map<String, Object>> countStudentData();
}
