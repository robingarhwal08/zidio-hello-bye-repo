package com.robin.hello_project.controller;

import com.robin.hello_project.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
//    HelloService helloService = new HelloService(); //old way to create an object
//    dependency injection using field method
//    @Autowired
//    HelloService helloService ;
//    dependency injection using contractor method
    final HelloService helloService;
    HelloController(HelloService helloService){
        this.helloService = helloService;

    }
    @GetMapping("/hello")
    String hello(){
      String str =  helloService.hello();
      return str;
    }

}
