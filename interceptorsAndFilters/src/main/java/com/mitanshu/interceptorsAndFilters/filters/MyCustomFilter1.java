package com.mitanshu.interceptorsAndFilters.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.http.HttpRequest;

// Note: we haven;t added @Component annotation here as like MyCustomFilter class
// so we need to manually register this custom filter. Plz check config package.
public class MyCustomFilter1 implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        System.out.println("prefilter-adv-1");

        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;

        String ccHeader = httpRequest.getHeader("X-Request-CC");

        if (ccHeader == null || ccHeader.isEmpty()) {
            httpResponse.setStatus(HttpServletResponse.SC_BAD_REQUEST); // 400
            httpResponse.getWriter().write("Missing header: X-Request-CC");
            return;
        }

        filterChain.doFilter(servletRequest, servletResponse);

        System.out.println("postfilter-adv-1");
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
