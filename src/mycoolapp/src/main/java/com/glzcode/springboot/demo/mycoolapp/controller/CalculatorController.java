package com.glzcode.springboot.demo.mycoolapp.controller;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calculator")
public class CalculatorController {

    @GetMapping
    public String calculator(){
        return "Welcome to Calculator!";
    }

    @PostMapping("/somar")
    public int sum(
           @RequestParam int a,
            @RequestParam int b){
        int total = a+b;
        return total;
    }

    @PostMapping("/sub")
    public int sub(
           @RequestParam int a,
            @RequestParam int b){
        int total = a-b;
        return total;
    }
    @PostMapping("/mult")
    public int mult(
           @RequestParam int a,
            @RequestParam int b){
        int total = a*b;
        return total;
    }
    @PostMapping("/div")
    public int div(
           @RequestParam int a,
            @RequestParam int b){
        int total = a/b;
        return total;
    }
}
