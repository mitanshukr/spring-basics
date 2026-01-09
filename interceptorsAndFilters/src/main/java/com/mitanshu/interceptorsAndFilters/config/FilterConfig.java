package com.mitanshu.interceptorsAndFilters.config;

import com.mitanshu.interceptorsAndFilters.filters.MyCustomFilter1;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<MyCustomFilter1> myCustomFilter1Reg() {
        FilterRegistrationBean<MyCustomFilter1> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new MyCustomFilter1());

        registrationBean.addUrlPatterns("/api/getUserWithHeader");

        registrationBean.setOrder(2);

        return registrationBean;
    }
}
