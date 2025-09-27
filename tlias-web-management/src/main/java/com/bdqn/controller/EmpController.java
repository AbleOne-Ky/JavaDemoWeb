package com.bdqn.controller;

import com.bdqn.pojo.Emp;
import com.bdqn.pojo.EmpQueryParam;
import com.bdqn.pojo.Result;
import com.bdqn.service.EmpService;
import jakarta.websocket.server.PathParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;


    //查询员工列表
    @GetMapping
    public Result list(EmpQueryParam empQueryParam) {
        log.info("查询员工列表，参数{}", empQueryParam);
        return Result.success(empService.getEmp(empQueryParam));
    }

    //添加员工
    @PostMapping
    public Result add(@RequestBody Emp emp) {
        log.info("添加员工{}", emp);
        empService.addEmp(emp);
        return Result.success();
    }

    //删除员工
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("删除员工，id{}", ids);
        empService.deleteEmp(ids);
        return Result.success();
    }

    //修改功能 - 查询回显
    @GetMapping("/{id}")
    public Result getEmpById(@PathVariable Integer id) {
        log.info("查询员工，id{}", id);
        Emp emp= empService.getEmpById(id);
        return Result.success(emp);
    }

    //修改员工信息
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工信息{}", emp);
        empService.updateEmp(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result getEmplList(){
        List< Emp> empList=empService.getEmpList();
        return Result.success(empList);
    }
}
