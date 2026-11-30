package com.msb.controller

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping

@Controller
class MyController {

    @RequestMapping("/test")
    fun test(): String {
        println("test 控制单元被访问>>>")
        return "/first.jsp"
    }

    @GetMapping("/test1")
    fun test1(): String {
        println("test1 控制单元被访问>>>")
        return "/first.jsp"
    }

    // http://localhost:8080/s1/test2?name=punk
    @RequestMapping("/test2", params = ["name"])
    fun test2(): String {
        println("test2 控制单元被访问>>>")
        return "/first.jsp"
    }

    @RequestMapping("/test3", headers = ["Cookie"])
    fun test3(): String {
        println("test3 控制单元被访问>>>")
        return "/first.jsp"
    }
}