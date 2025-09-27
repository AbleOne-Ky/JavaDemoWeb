package com.bdqn.service;


import com.bdqn.pojo.JobOption;
import com.bdqn.pojo.StudentOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();

    List<Map<String, Object>> getStudentDegreeData();


    StudentOption getStudentCountData();
}
