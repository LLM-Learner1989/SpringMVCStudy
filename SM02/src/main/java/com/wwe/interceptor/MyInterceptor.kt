package com.wwe.interceptor

import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.web.servlet.HandlerInterceptor
import org.springframework.web.servlet.ModelAndView
import java.lang.Exception

class MyInterceptor : HandlerInterceptor {

    override fun preHandle(request: HttpServletRequest, response: HttpServletResponse, handler: Any): Boolean {
        println("preHandle invoked>>>")
        // response.sendRedirect("/s2/maintainer.jsp")
        return true
    }

    override fun postHandle(
        request: HttpServletRequest,
        response: HttpServletResponse,
        handler: Any,
        modelAndView: ModelAndView?
    ) {
        println("postHandle invoked>>>")

        // mask 敏感词汇
        val msg = modelAndView?.modelMap?.get("msg") as? String
        if (msg?.contains("Holly Shit>>>") == true) {
            val maskedMsg = msg.replace("Holly Shit>>>", "***")
            modelAndView?.modelMap?.put("msg", maskedMsg)
        }
    }

    override fun afterCompletion(
        request: HttpServletRequest,
        response: HttpServletResponse,
        handler: Any,
        ex: Exception?
    ) {
        println("afterCompletion invoked>>>")
        println("ex: $ex")
    }
}