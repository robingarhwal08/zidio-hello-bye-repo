package com.robin.hello_project.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {
  public String hello(){
        return "hello World!";
    }
}
