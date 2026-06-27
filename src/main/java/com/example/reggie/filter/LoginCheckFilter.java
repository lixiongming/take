package com.example.reggie.filter;

import com.alibaba.fastjson.JSON;
import com.example.reggie.common.BaseContent;
import com.example.reggie.common.R;
import com.example.reggie.entity.Employee;
import com.example.reggie.entity.User;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.AntPathMatcher;


import java.io.IOException;

@Slf4j
@WebFilter(filterName = "loginCheckFilter", urlPatterns = "/*")
public class LoginCheckFilter implements Filter {
    //路径匹配器，支持通配符
    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //获取本地请求路径
        String requestURI = request.getRequestURI();

        //添加本次过滤条件
        String[] urls = new String[]{
                "/employee/login",
                "/employee/logout",
                "/backend/**",
                "/front/**",
                "/common/**",
                "/user/sendMsg",
                "/user/login"
        };


        //判断请求是否需要处理
        boolean blen = check(urls, requestURI);

        //如果不处理，放行
        if (blen) {
            filterChain.doFilter(request, response);
            return;
        }

        //如果没有登录
        Employee employee = (Employee) request.getSession().getAttribute("employee");
        if (employee != null) {
            BaseContent baseContent = new BaseContent();
            baseContent.setCurrentId(employee.getId());
            filterChain.doFilter(request, response);
            return;
        }

        //如果没有登录
        User user = (User) request.getSession().getAttribute("user");
        if (user != null) {
            BaseContent baseContent = new BaseContent();
            baseContent.setCurrentId(user.getId());
            filterChain.doFilter(request, response);
            return;
        }

        response.getWriter().write(JSON.toJSONString(R.error("NOTLOGIN")));
    }

    /**
     * 校验路径是否存在
     *
     * @param urls
     * @param requestURI
     * @return
     */
    public boolean check(String[] urls, String requestURI) {
        for (String url : urls) {
            boolean match = PATH_MATCHER.match(url, requestURI);
            if (match) {
                return true;
            }
        }
        return false;
    }
}
