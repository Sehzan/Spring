package com.hitech.WebApp.Controllers;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrimaryController
{
    @RequestMapping("/")
    public String homePage()
    {
        return "Welcome to Hi-Tech";
    }

    @RequestMapping("/about")
    public String about()
    {
        return "About us!";
    }
}
