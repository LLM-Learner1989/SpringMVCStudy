package com.msb.controller

import com.msb.pojo.Student
import com.msb.pojo.User
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseBody
import java.util.Arrays

@Controller
class MyController {

    @RequestMapping(value = ["/response"], produces = ["application/json;charset=UTF-8"])
    @ResponseBody
    fun testResponse(): String {
        return "hello 布朗森.里德"
    }

    @RequestMapping("/student")
    @ResponseBody
    fun testStudent(): Student {
        return Student(1, "punk")
    }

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

    @PostMapping("/testform")
    fun testform(req: HttpServletRequest, resp: HttpServletResponse): String {
        val uname = req.getParameter("uname")
        val pwd = req.getParameter("pwd")
        val sex = req.getParameter("sex")
        val hobby = req.getParameterValues("hobby")
        println("uname: $uname, pwd: $pwd, sex: $sex, hobby: ${hobby.contentToString()}")

        return "/first.jsp"
    }

    @PostMapping("/testform2")
    fun testform2(
        @RequestParam("uname") name: String,
        @RequestParam("age") age: String,
        @RequestParam("sex") sex: String,
        @RequestParam("hobby") hobby: Array<String>?
    ): String {
        println("uname: $name, age: $age, sex: $sex, hobby: ${hobby.contentToString()}")
        return "/first.jsp"
    }

    @PostMapping("/testform3")
    fun testform3(user: User): String {
        println(user)
        return "/first.jsp"
    }
}