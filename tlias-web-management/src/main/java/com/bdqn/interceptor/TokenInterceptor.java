package com.bdqn.interceptor;

import com.bdqn.utils.CurrentHolder;
import com.bdqn.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 拦截器
 */
@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)  {
        // 获取请求头中的令牌（token）
        String token = request.getHeader("token");
        // 判断令牌是否存在 令牌不存在 则报401
        if (token == null || token.isEmpty()){
            log.info("请求头中无令牌,返回401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return  false;
        }
        // 验证令牌
        Claims claims = null;
        try {
            claims = JwtUtils.parseJWT(token);
            // 通过令牌验证,获取员工id 并将员工id保存到当前线程中
            Integer empId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


        // 放行
        log.info("令牌验证通过,放行");
        // 移除当前线程中的数据
        CurrentHolder.remove();
        return true;

    }
}
