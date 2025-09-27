package com.bdqn.service;

import com.bdqn.anno.Log;
import com.bdqn.mapper.DeptMapper;
import com.bdqn.pojo.Dept;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper mapper;
    @Override
    public List<Dept> getDept() {
        return mapper.getDept();
    }

    @Log
    @Override
    public Integer deleteDept(Integer id) {
        return mapper.deleteDept(id);
    }

    @Log
    @Override
    public Integer updateDept(Dept dept) {
        return mapper.updateDept(dept);
    }

    @Log
    @Override
    public Integer addDept(Dept dept) {
        return mapper.addDept(dept);
    }

    @Override
    public Dept getDeptById(Integer id) {
        return mapper.getDeptById(id);
    }
}
