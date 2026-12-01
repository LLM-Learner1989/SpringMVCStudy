package com.wwe.controller

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.RequestMapping

@Controller
class MyController {

    @RequestMapping("/jsp")
    fun accessJsp(): String {
        return "/WEB-INF/jsp/first.jsp"
    }
}