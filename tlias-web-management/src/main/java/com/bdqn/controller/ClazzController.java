package com.bdqn.controller;

import com.bdqn.pojo.*;
import com.bdqn.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    //查询所有班级信息+分页+模糊查询
    @GetMapping
    public Result getClazz(EmpQueryParam clazzQueryParam){
        log.info("查询所有班级信息{}",clazzQueryParam);
        return Result.success(clazzService.getClazz(clazzQueryParam));
    }

    //新增班级信息
    @PostMapping
    public Result addClazz(@RequestBody Clazz clazz){
        log.info("添加班级信息{}",clazz);
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzService.addClazz(clazz);
        return Result.success();
    }

    //查询回显-修改班级信息的前提
    @GetMapping("/{id}")
    public Result getClazzById(@PathVariable Integer id){
        log.info("查询回显-修改班级信息前提{}",id);
        Clazz clazz= clazzService.getClazzById(id);
        return Result.success(clazz);
    }

    //修改班级信息
    @PutMapping
    public Result updateClazz(@RequestBody Clazz clazz){
        log.info("修改班级信息{}",clazz);
        clazz.setUpdateTime(LocalDateTime.now());
        clazzService.updateClazz(clazz);
        return Result.success();
    }


    //删除班级信息
    @DeleteMapping("/{id}")
    public Result deleteClazz(@PathVariable Integer id){
        log.info("删除班级信息{}",id);
        clazzService.deleteClazz(id);
        return Result.success();
    }


    @GetMapping("/list")
    public Result getClazzList(){
        log.info("查询所有班级信息");
        List<Clazz> clazzList= clazzService.getClazzList();
        return Result.success(clazzList);
    }
}
