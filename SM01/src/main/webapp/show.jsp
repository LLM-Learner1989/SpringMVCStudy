<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
    <%--定义表单--%>
    <form action="testform" method="post">
        <p>
            用户名：<input type="text" name="uname">
        </p>
        <p>
            密码：<input type="password" name="pwd">
        </p>
        <p>
            性别：
            男 <input type="radio" name="sex" value="男">
            女 <input type="radio" name="sex" value="女">
        </p>
        <p>
            爱好：
            吃 <input type="checkbox" name="hobby" value="吃">
            喝 <input type="checkbox" name="hobby" value="喝">
        </p>
        <p>
            <input type="submit" value="提交">
        </p>
    </form>
</body>
</html>