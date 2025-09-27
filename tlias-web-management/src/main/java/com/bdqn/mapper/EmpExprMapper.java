package com.bdqn.mapper;

import com.bdqn.pojo.Emp;
import com.bdqn.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EmpExprMapper {

    void insertEmpExpr(List<EmpExpr> empExprList);

    void deleteEmpExpr(List<Integer> emp_ids);



}
