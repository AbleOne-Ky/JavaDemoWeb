package com.bdqn.filter;

import com.bdqn.utils.CurrentHolder;
import com.bdqn.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

/*过滤器*/
@Slf4j
@WebFilter("/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws ServletException, IOException {
        //请求对象
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        //响应对象
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        // 获取请求路径
        StringBuffer requestURL = request.getRequestURL();
        // 判断请求路径是否是登录接口 登录接口不进行拦截
        if (requestURL.toString().contains("login")){
            log.info("登录接口,直接放行");
            filterChain.doFilter(request,response);//直接放行
            return;
        }

        // 获取请求头中的令牌（token）
        String token = request.getHeader("token");
        // 判断令牌是否存在 令牌不存在 则报401
        if (token == null || token.isEmpty()){
            log.info("请求头中无令牌,返回401");
            response.setStatus(401);
            return;
        }
        // 验证令牌
        try {
            Claims claims = JwtUtils.parseJWT(token);

            // 通过令牌验证,获取员工id 并将员工id保存到当前线程中
            Integer empId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        // 放行
        log.info("令牌验证通过,放行");
        filterChain.doFilter(request,response);

        // 移除当前线程中的数据
        CurrentHolder.remove();
    }
}
