package com.sumit.demo.service;

import com.sumit.demo.repository.DevRepo;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@Service
public class DevService {

    private DevRepo repo;

    public DevService(DevRepo repo){
        this.repo = repo;
    }

    public void compile(){
        // repo.equals();
        System.out.println("Compiling the source code");
    }

}
