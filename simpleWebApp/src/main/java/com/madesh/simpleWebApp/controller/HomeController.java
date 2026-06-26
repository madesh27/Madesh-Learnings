package com.madesh.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/omniapp")
    public  String greet() {
        return "Welcome to madesh webpage";
    }

    @RequestMapping("/about")
    public String about() {

        return "Hi babe how r u";
    }
}
