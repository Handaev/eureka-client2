package org.example.eurekaclient2.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/new")
public class EurekaController {

    @GetMapping("/test")
    public String test() {
        return "test2";
    }
}
