package com.authservicejune.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin")
public class WelcomeController {
   //http://localhost:8080/api/v1/admin/welcome
   @GetMapping("/welcome")
    public String hello(){
       return "hello";
   }
    @GetMapping("/hi")
    public String hi(){
       return "hi";
    }
}
