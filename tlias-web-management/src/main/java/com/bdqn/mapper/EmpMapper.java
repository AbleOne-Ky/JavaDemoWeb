package com.bdqn.mapper;

import com.bdqn.pojo.Emp;
import com.bdqn.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {



    List<Emp> getEmp(EmpQueryParam empQueryParam);

    //Options是获取插入数据之后生成的id
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp(username, name, gender, phone, job, salary,image, entry_date, dept_id, create_time, update_time)" +
            " VALUES (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    void deleteEmp(List<Integer> ids);


    Emp getEmpById(Integer id);

    void updateEmp(Emp emp);

    List<Map<String, Object>> countEmpJobData();

    List<Map<String, Object>> getEmpGenderData();

    @Select("select * from emp")
    List<Emp> getEmpList();

    @Select("select * from emp where username=#{username} and password=#{password}")
    Emp getLoginByNameAndPwd(Emp emp);
}
