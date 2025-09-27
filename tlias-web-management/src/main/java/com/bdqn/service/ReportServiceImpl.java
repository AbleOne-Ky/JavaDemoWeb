package com.bdqn.service;

import com.bdqn.mapper.EmpMapper;
import com.bdqn.mapper.StudentMapper;
import com.bdqn.pojo.JobOption;
import com.bdqn.pojo.StudentOption;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService{

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private StudentMapper studentMapper;


    @Override
    public JobOption getEmpJobData() {
        //查询员工分组后的数据，职位和数量
       List<Map<String,Object>> jobList=empMapper.countEmpJobData();

       //解析 职位和 数量数据
        List<Object> pos = jobList.stream().map(item -> item.get("pos")).toList();
        List<Object> num = jobList.stream().map(item -> item.get("num")).toList();
        return new JobOption(pos,num);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.getEmpGenderData();
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {

        return studentMapper.getStudentDegreeData();
    }

    @Override
    public StudentOption getStudentCountData() {
        List<Map<String,Object>> clazzLi = studentMapper.countStudentData();
        List<Object> clazz = clazzLi.stream().map(item -> item.get("clazzList")).toList();
        List<Object> num = clazzLi.stream().map(item -> item.get("dataList")).toList();
        return new StudentOption(clazz,num);
    }
}
