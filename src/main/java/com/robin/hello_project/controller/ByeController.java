package com.robin.hello_project.controller;

import com.robin.hello_project.service.ByeService;
import com.robin.hello_project.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ByeController {
//    this old way to crate object and dependecny injection
//    ByeService byeService = new ByeService();

//    dependency injection using feild method
//    @Autowired
//    ByeService byeService;

//    denpendeny injection using contractor method
   final ByeService byeService;
    ByeController (ByeService byeService){
        this.byeService = byeService;
    }
    @GetMapping("/bye")
    String bye(){
        return byeService.bye();
    }
}
