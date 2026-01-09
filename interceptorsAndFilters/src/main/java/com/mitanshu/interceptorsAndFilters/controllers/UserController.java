package com.mitanshu.interceptorsAndFilters.controllers;

import com.mitanshu.interceptorsAndFilters.services.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class UserController {

    @Autowired
    User user;

    @GetMapping(path = "/getUser")
    public String getUser(){
        user.getUser();
        return "success";
    }

    @GetMapping(path = "/getUserWithHeader")
    public String getUser1(){
        user.getUser();
        return "success";
    }


}
