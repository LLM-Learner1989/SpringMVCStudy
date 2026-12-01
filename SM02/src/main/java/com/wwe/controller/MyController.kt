package com.wwe.controller

import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping

@Controller
class MyController {

    @RequestMapping("/jsp")
    fun accessJsp(map: MutableMap<String, Any>): String {
        // return "/WEB-INF/jsp/first.jsp"

        map["msg"] = "Hi, Holly Shit>>>"

        10 / 0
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

    @RequestMapping("/error")
    fun test03(): String {
        10 / 0
        return "forward:/index.jsp"
    }

    @RequestMapping("/t1")
    fun testForward(req: HttpServletRequest, response: HttpServletResponse) {
        req.getRequestDispatcher("/forward.jsp").forward(req, response)
    }

    @RequestMapping("/t3")
    fun testForward2(): String {
        return "forward:/maintainer.jsp"
    }

    @RequestMapping("/t4")
    fun testForward3(): String {
        // Message JSP file [/WEB-INF/jsp/maintainer.jsp.jsp] not found
        // Message JSP file [/WEB-INF/jsp/forward.jsp.jsp] not found
        return "/forward.jsp"
    }

    @RequestMapping("/t2")
    fun testRedirect(req: HttpServletRequest, response: HttpServletResponse) {
        response.sendRedirect(req.contextPath + "/direct.jsp")
    }

    @RequestMapping("/t5")
    fun testRedirect(): String {
        return "redirect:/direct.jsp"
    }

    @RequestMapping("/t6")
    fun testRedirect1(): String {
        // Message JSP file [/WEB-INF/jsp/direct.jsp.jsp] not found
        return "/direct.jsp"
    }
}