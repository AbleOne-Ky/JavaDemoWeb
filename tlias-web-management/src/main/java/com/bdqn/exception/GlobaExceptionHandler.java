package com.bdqn.exception;

import com.bdqn.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理
 */
@Slf4j
@RestControllerAdvice
public class GlobaExceptionHandler {

    public Result handleException(Exception e) {
        log.error("出错啦", e);
        return Result.error("出错啦");
    }
}
