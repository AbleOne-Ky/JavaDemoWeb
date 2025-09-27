package com.bdqn.mapper;

import com.bdqn.pojo.Clazz;
import com.bdqn.pojo.Emp;
import com.bdqn.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ClazzMapper {



    //查询班级 信息+分页+条件(模糊查询那些)
    List<Clazz> getClazz(EmpQueryParam clazzQueryParam);


    //添加班级
    @Insert("insert into clazz(name, room, begin_date, end_date, master_id, subject,create_time,update_time) "+
            " VALUES (#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{createTime},#{updateTime})")
    void insert(Clazz clazz);


    //根据id查询班级信息
    Clazz getClazzById(Integer id);

    //修改班级信息
    void updateClazz(Clazz clazz);

    //删除班级
    @Delete("delete from clazz where id=#{id}")
    void deleteClazz(Integer id);

    @Select("select  * from clazz")
    List<Clazz> getClazzList();
}
