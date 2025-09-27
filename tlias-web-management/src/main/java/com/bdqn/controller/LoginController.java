package com.bdqn.controller;

import com.bdqn.pojo.Emp;
import com.bdqn.pojo.LoginInfo;
import com.bdqn.pojo.Result;
import com.bdqn.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LoginController {


    @Autowired
    private EmpService empService;

    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("登录，参数{}", emp);
        LoginInfo loginInfo= empService.getLogin(emp);
        if (loginInfo!=null){
            return Result.success(loginInfo);
        }
        return Result.error("用户名或密码错误");

    }
}
