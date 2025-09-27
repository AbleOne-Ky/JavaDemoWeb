package com.bdqn.service;

import com.bdqn.mapper.EmpExprMapper;
import com.bdqn.mapper.EmpMapper;
import com.bdqn.pojo.*;
import com.bdqn.utils.CurrentHolder;
import com.bdqn.utils.JwtUtils;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements  EmpService{

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;


    /**
     * 获取员工列表
     * SQL语句结尾不要加分号（；）
     * PageHelper只会对紧跟在其后的第一条SQL语句进行分页处理
     * PageHelper是springboot的分页插件，必须要先下载 才能使用
     */
    @Override
    public PageResult<Emp> getEmp(EmpQueryParam empQueryParam) {
        //分页总数
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
        //算出分页页码，分页几行
        List<Emp> rows = empMapper.getEmp(empQueryParam);
        Page<Emp> p=(Page<Emp>) rows;
        //封装分页结果
        return new PageResult<Emp>(p.getTotal(), p.getResult());
    }


    /**
     * 添加员工+员工经历
     * @param emp
     * @return
     */
    //@Transactional 事务异常,对于没问题的代码则提交，有问题则回滚，但是对于手动添加的异常检测不到
    // rollbackFor = Exception.class)表示所有发现的异常都回滚
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addEmp(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);

        //CollectionUtils.isEmpty(集合名); 判断集合是否为空
        List<EmpExpr> list= emp.getExprList();
        if (!CollectionUtils.isEmpty(list)){
            for (EmpExpr empExpr : list) {
                empExpr.setEmpId(emp.getId());
            }
            empExprMapper.insertEmpExpr(list);
        }
    }

    /**
     * 批量删除员工+员工经历
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteEmp(List<Integer> ids) {
        //批量删除员工信息
        empMapper.deleteEmp(ids);

        //批量删除员工经历
        empExprMapper.deleteEmpExpr(ids);
    }

    //查询回显-修改员工的功能的前提
    @Override
    public Emp getEmpById(Integer id) {
        return empMapper.getEmpById(id);
    }

    /**
     * 修改员工信息
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateEmp(Emp emp) {
        //1.修改员工信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateEmp(emp);

        //2.修改员工经历
        //2.1 删除员工经历
        empExprMapper.deleteEmpExpr(Arrays.asList(emp.getId()));
        //2.2 添加员工经历
        List<EmpExpr> list= emp.getExprList();
        if (!CollectionUtils.isEmpty(list)){
            for (EmpExpr empExpr : list) {
                empExpr.setEmpId(emp.getId());
            }
            empExprMapper.insertEmpExpr(list);
        }
    }

    //查询所有员工信息
    @Override
    public List<Emp> getEmpList() {

        return empMapper.getEmpList();
    }

    //登录功能
    @Override
    public LoginInfo getLogin(Emp emp) {
       Emp loginEmp =  empMapper.getLoginByNameAndPwd(emp);
       if (loginEmp!=null){
           Map<String, Object> map = new HashMap<>();
           map.put("id", loginEmp.getId());
           map.put("username", loginEmp.getUsername());
           String token = JwtUtils.generateJwt(map);//生成令牌
           return new LoginInfo(loginEmp.getId(), loginEmp.getUsername(), loginEmp.getName(), token);
       }
        return null;
    }

}
