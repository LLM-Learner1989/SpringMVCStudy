package com.msb.controller

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.RequestMapping

@Controller
class MyController {

    @RequestMapping("/test")
    fun test(): String {
        println("test 控制单元被访问>>>")
        return "/first.jsp"
    }
}