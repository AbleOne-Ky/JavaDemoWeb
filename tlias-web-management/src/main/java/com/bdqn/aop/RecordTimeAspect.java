package com.bdqn.aop;

import com.bdqn.mapper.OperateLogMapper;
import com.bdqn.pojo.OperateLog;
import com.bdqn.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Aspect // 表示当前类是一个切面类
@Component  // 表示当前类被Spring托管
public class RecordTimeAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;
    //Aop切面通知方式一
   /* @Around("execution(* com.bdqn.service.impl.*.*(..))")
    public Object recordTime(ProceedingJoinPoint joinPoint) throws Throwable {
        // 记录开始时间
        long begin = System.currentTimeMillis();
        // 获取目标类名称
        String name = joinPoint.getTarget().getClass().getName();
        System.out.println("获取目标类名称：" + name);
        // 获取目标方法名
        String name1 = joinPoint.getSignature().getName();
        System.out.println("获取目标方法名：" + name1);



        // 执行目标方法
        Object proceed = joinPoint.proceed();

        // 记录结束时间
        long end = System.currentTimeMillis();
        System.out.println("方法执行耗时：" + (end - begin));
        return proceed;
    }*/


    //Aop切面通知方式二
    @Around("@annotation(com.bdqn.anno.Log)")
    public Object recordTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long beginTime = System.currentTimeMillis();//记录开始时间
        long endTime = System.currentTimeMillis();//记录结束时间
        Object proceed = joinPoint.proceed();

        OperateLog operateLog  = new OperateLog();
        operateLog .setOperateEmpId(CurrentHolder.getCurrentId());
        operateLog .setOperateTime(LocalDateTime.now());//操作时间
        operateLog .setClassName(joinPoint.getTarget().getClass().getName());//类名
        operateLog.setMethodName(joinPoint.getSignature().getName()); //方法名
        operateLog.setMethodParams(Arrays.toString(joinPoint.getArgs())); //方法参数
        operateLog.setReturnValue(proceed != null ?  proceed.toString() : "void");//方法返回值
        operateLog.setCostTime(endTime - beginTime);//方法耗时

        operateLogMapper.insert(operateLog);
        return proceed;
    }

}
