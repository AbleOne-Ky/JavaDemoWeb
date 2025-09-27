package com.bdqn.controller;


import com.bdqn.pojo.JobOption;
import com.bdqn.pojo.Result;
import com.bdqn.pojo.StudentOption;
import com.bdqn.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;


@RequestMapping ("/report")
@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;



    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
       List<Map<String,Object>> list=reportService.getEmpGenderData();
       return Result.success(list);
    }

    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){
        List<Map<String,Object>> list=reportService.getStudentDegreeData();
        return Result.success(list);
    }

    @GetMapping("/studentCountData")
    public Result getStudentCountData(){
        StudentOption jobOption= reportService.getStudentCountData();
        return Result.success(jobOption);
    }

}
