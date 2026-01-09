package com.mitanshu.interceptorsAndFilters.filters;

import jakarta.servlet.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(1)
public class MyCustomFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        System.out.println("prefilter-1");

        filterChain.doFilter(servletRequest, servletResponse);

        System.out.println("postfilter-1");
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
