package com.Padmaja.SimpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController //or you can use @Controller and @ResponseBody
public class HomeController {

    @RequestMapping("/")
    public String greet(){
        return "Welcome to Padmaja's Website !!!";
    }

    @RequestMapping("/about")
    public String about(){
        return "We dont teach , we Educate!!";
    }
}
