package com.bdqn.controller;

import com.bdqn.mapper.DeptMapper;
import com.bdqn.pojo.Dept;
import com.bdqn.pojo.Result;
import com.bdqn.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * RequestMapping 对于相同的请求路径，可以配置一个方法，使用@RequestMapping注解，方法参数可以配置多个，多个参数会自动封装成对象
 */
@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result list(){
        System.out.println("查询所有数据");
        List<Dept> dept = deptService.getDept();
        return Result.success(dept);
    }

    @DeleteMapping
    public Result delete(Integer id){
        log.info("删除数据");
        return Result.success(deptService.deleteDept(id));
    }

    /**
     *
     * @PathVariable 路径参数 针对于@GetMapping("/depts/{id}")的{id}这种类型去使用
     * @return
     */

    @GetMapping("/{id}")
    public Result  getDeptById(@PathVariable Integer id){
        log.info("查询数据");
        return Result.success(deptService.getDeptById(id));
    }


    @PutMapping
    public Result update(@RequestBody Dept dept){
        log.info("修改数据");
        dept.setUpdateTime(LocalDateTime.now());
        return Result.success(deptService.updateDept(dept));
    }

    @PostMapping
    public Result add(@RequestBody Dept dept){
        log.info("添加数据");
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        return Result.success(deptService.addDept(dept));
    }
}
