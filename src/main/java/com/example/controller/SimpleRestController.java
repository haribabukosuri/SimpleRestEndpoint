package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;

@RestController
@RequestMapping("/SimpleRestEndpoint")
public class SimpleRestController {

    @GetMapping("/wish")
    public String sendMessage(){
        LocalTime now = LocalTime.now();
        int hour = now.getHour();
        if(hour >= 6 && hour < 12){
            return "Good Morning";
        } else if(hour >= 12 && hour < 18) {
            return "Good Afternoon";
        }else {
            return "Good Evening";
        }
    }
}
