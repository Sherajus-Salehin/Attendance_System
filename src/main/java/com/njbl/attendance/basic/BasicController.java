package com.njbl.attendance.basic;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo")
public class BasicController {
    @GetMapping
    public String demo(){
        return "working";
    }
}
