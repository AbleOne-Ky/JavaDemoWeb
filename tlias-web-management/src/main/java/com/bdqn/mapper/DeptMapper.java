package com.bdqn.mapper;

import com.bdqn.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

    @Select("select id, name, create_time, update_time from dept order by update_time  desc ")
    List<Dept> getDept();

    @Delete("delete from dept where id=#{id}")
    Integer deleteDept(Integer id);

    @Update("update dept set name=#{name},update_time=#{updateTime} where id=#{id}")
    Integer updateDept(Dept dept);

    @Insert("insert into dept(name, create_time, update_time) values(#{name}, #{createTime}, #{updateTime})")
    Integer addDept(Dept dept);

    @Select("select id, name, create_time, update_time from dept where id=#{id}")
    Dept getDeptById(Integer id);
}
