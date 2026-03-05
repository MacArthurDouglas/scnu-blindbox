package com.startech.controller;

import com.startech.pojo.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/items")
public class ItemController {

    @PostMapping("/submit")
    public Result submit(){



        return Result.success();
    }
    @GetMapping
    public Result getItems(){
        return Result.success(); 
    }
}
