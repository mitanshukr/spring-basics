package com.mitanshu.interceptorsAndFilters;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class InterceptorsAndFiltersApplication {

	public static void main(String[] args) {
		SpringApplication.run(InterceptorsAndFiltersApplication.class, args);
	}

}
