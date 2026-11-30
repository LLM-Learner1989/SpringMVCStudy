package com.msb.pojo

data class User(
    var uname: String = "",
    var age: String = "",
    var sex: String = "",
    var hobby: Array<String>? = null
) {
    override fun toString(): String {
        return "User(uname='$uname', age='$age', sex='$sex', hobby=${hobby?.contentToString()})"
    }
}
