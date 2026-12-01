package com.msb.pojo

import com.fasterxml.jackson.annotation.JsonFormat
import java.util.Date

/**
 * Kotlin + Jackson 黄金法则
 * 写 SpringMVC POJO 时：
 *
 * ✅ 用 var（至少不要 private），保证 Jackson 能读写
 * ✅ 所有属性给默认值，保证有无参构造
 * ❌ 别用 private val，Jackson 看不到
 * ❌ 别用主构造参数做 data class 的唯一属性（没有默认值就无无参构造）
 * 记住这四点，Kotlin + SpringMVC 绑定/序列化就不会再踩坑 🎯
 */
data class Student(
    var id: Int = 0,
    var name: String = "",
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    var date: Date = Date()
) {
    override fun toString(): String {
        return "Student(id=$id, name='$name', date=$date)"
    }
}