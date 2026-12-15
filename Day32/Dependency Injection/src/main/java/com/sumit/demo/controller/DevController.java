package com.sumit.demo.controller;

import com.sumit.demo.service.DevService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Component
@Controller
public class DevController {
    private DevService service;

    @Autowired
    public void setLaptop(DevService service){
        this.service = service;
    }

    public void build(){
        service.compile();
        System.out.println("Working on project");
    }

}
