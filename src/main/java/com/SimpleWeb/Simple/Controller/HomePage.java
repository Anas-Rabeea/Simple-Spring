package com.SimpleWeb.Simple.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomePage {

    @RequestMapping("/home")
    public String home()
    {
        return "Hi from home page Again" ;
    }
}
