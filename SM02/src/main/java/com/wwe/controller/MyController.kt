package com.wwe.controller

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping

@Controller
class MyController {

    @RequestMapping("/jsp")
    fun accessJsp(): String {
       // return "/WEB-INF/jsp/first.jsp"
        return "first"
    }

    @GetMapping("/user/{id}")
    fun test01(@PathVariable id: Int): String {
        println("id:$id")
        return "forward:/index.jsp"
    }

    @DeleteMapping("/user/{id}")
    fun test02(@PathVariable id: Int): String {
        println("id:$id")
        return "forward:/index.jsp"
    }
}