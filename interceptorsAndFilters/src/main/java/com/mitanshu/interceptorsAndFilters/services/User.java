package com.mitanshu.interceptorsAndFilters.services;

import com.mitanshu.interceptorsAndFilters.annotations.MyCustomAnnotation;
import org.springframework.stereotype.Service;

@Service
public class User {
    @MyCustomAnnotation(name = "mitanshu")
    public void getUser(){
        // some business logic
        System.out.println("inside getUser service");
    }
}
