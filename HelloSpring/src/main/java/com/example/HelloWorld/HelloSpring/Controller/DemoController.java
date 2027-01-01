package com.example.HelloWorld.HelloSpring.Controller;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/hello")
    public String SayHello()
    {
        return "Hello World";
    }

     @GetMapping("/hello/{name}")
    public String SayHello(@PathVariable String name)
    {
        return "Hello " + name;
    }

    @GetMapping("/")
    public String FixError()
    {
        return "Please use /hello or /hello/{name} to access the endpoints.";
    }

    final String name = "admin";
    final String password = "12345";

    @GetMapping("/login/{name}/{password}")
    public String LogIn(@PathVariable String name, @PathVariable String password)
    {
        if(name.equals(this.name) && password.equals(this.password))
        {
            return "Welcome Congratulations, " + name+" You have successfully logged in.";
        }
        else
        {
            return "Invalid credentials.";
        }
        //new branch created and added comments in controller -shubham mhetta
    }
}

