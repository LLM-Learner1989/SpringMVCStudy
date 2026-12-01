package com.wwe.controller

import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

/**
 * 全局异常处理控制器
 */
@ControllerAdvice
class ExceptionController {

    @ExceptionHandler(ArithmeticException::class, NullPointerException::class)
    fun error(): String {
        println("error invoked>>>")
        return "redirect:/maintainer.jsp"
    }
}