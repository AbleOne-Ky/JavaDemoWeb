package com.bdqn.controller;

import com.bdqn.pojo.EmpQueryParam;
import com.bdqn.pojo.Result;
import com.bdqn.pojo.Student;
import com.bdqn.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RequestMapping("/students")
@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    //批量删除 两个方法
    /*@DeleteMapping("/{ids}")
    public Result delete(@PathVariable String ids) {
        log.info("删除学生，id{}", ids);
        String [] parts=ids.split(",");
        List<Integer> objects = new ArrayList<>();
        for (String part : parts){
            Integer a=Integer.parseInt(part.trim());
            objects.add(a);
        }
        studentService.deleteStudent(objects);
        return Result.success();
    }*/

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids) {
        log.info("删除学生，id{}", ids);
        studentService.deleteStudent(ids);
        return Result.success();
    }


    //查询学生信息
    @GetMapping
    public Result list(EmpQueryParam empQueryParam) {
        log.info("查询所有学生信息{}", empQueryParam);
        return Result.success(studentService.getStudent(empQueryParam));
    }

    //新增学生信息
    @PostMapping
    public Result add(@RequestBody Student student) {
        log.info("新增学生信息{}", student);
        student.setViolationScore((short) 0);
        student.setViolationCount((short) 0);
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentService.addStudent(student);
        return Result.success();
    }

    //查询回显
    @GetMapping("/{id}")
    public Result getStuById(@PathVariable Integer id) {
        log.info("查询回显{}", id);
        Student student = studentService.getStuById(id);
        return Result.success(student);
    }


    //修改学生信息
    @PutMapping
    public Result update(@RequestBody Student student) {
        log.info("修改学生信息{}", student);
        student.setUpdateTime(LocalDateTime.now());
        studentService.updateStudent(student);
        return Result.success();
    }


    //违纪处理
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score) {
        System.out.println("id："+id);
        System.out.println("即将扣分分数："+score);
        Student student = studentService.getStuById(id);
        student.setId(id);
        if(score>0){
            student.setViolationScore((short) (student.getViolationScore()+score));
            student.setViolationCount((short) (student.getViolationCount()+1));
        }else{
            student.setViolationScore((short) (student.getViolationScore()-score));
            student.setViolationCount((short) (student.getViolationCount()-1));
        }
        if (student.getViolationScore()<0){
            student.setViolationScore((short) 0);
            return Result.error("扣分不能小于0");
        }
        student.setUpdateTime(LocalDateTime.now());
        studentService.updateStudent(student);
        return Result.success();
    }
}
