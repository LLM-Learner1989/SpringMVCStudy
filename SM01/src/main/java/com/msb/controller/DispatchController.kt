package com.msb.controller

import jakarta.servlet.http.HttpServletRequest
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.servlet.View
import org.springframework.web.servlet.view.InternalResourceView
import org.springframework.web.servlet.view.RedirectView

@Controller
class DispatchController {

    @RequestMapping("/v")
    fun testView(): View {
        return InternalResourceView("/first.jsp")
    }

    @RequestMapping("/v1")
    fun testView2(req: HttpServletRequest): View {
        return RedirectView(req.contextPath + "/first.jsp")
    }

    @RequestMapping("/r")
    fun testRedirect(): String {
        return "redirect:/first.jsp"
    }

    @RequestMapping("/f")
    fun testForward(): String {
        return "forward:/first.jsp"
    }

}