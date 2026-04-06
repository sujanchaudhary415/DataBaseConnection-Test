package com.sujan.simplewebapp.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HomeController {
    @RequestMapping("/")
    public String greet()
    {
        return "Hi i am sujan";
    }

    @RequestMapping("/about")
    public String about()
    {
        return "Hi am about";
    }
}
