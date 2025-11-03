<%@ taglib prefix="C" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>LOGIN</title>
    <style>
        body {
            font-family: Arial, Helvetica, sans-serif;
            background: #f2f2f2
        }

        .login-box {
            width: 400px;
            margin: 80px auto;
            background: white;
            padding: 30px;
            box-shadow: 0 0 8px rgba(0, 0, 0, .3);
            border-radius: 10px;
        }

        .login-box h2 {
            text-align: center;
            margin-bottom: 25px;
        }

        .form-group {
            margin-bottom: 15px;
        }

        label {
            display: block;
        }

        input[type=text], input[type=password] {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border-radius: 5px;
            border: 1px solid #ccc;
        }

        .error {
            color: red;
            margin-bottom: 15px;
            text-align: center;
        }

        button {
            width: 100%;
            padding: 10px;
            background: #4CAF50;
            border: none;
            color: white;
            font-size: 16px;
            border-radius: 5px;
        }

        button:hover {
            background: #4CAF50;
        }
    </style>
</head>
<body>
<div class="login-box">
    <h2>LOGIN</h2>
    <C:if test="${not empty error}">
        <div class="error">${error}</div>
    </C:if>

    <form action="<%=request.getContextPath()%>/CustomerController/login" method="post">
        <div class="form-group">
            <label for="username">Tên đăng nhập</label>
            <input type="text" name="username" id="username" placeholder="Nhật tên đăng nhập">
        </div>
        <div class="form-group">
            <label for="password">Mật Khẩu</label>
            <input type="password" name="password" id="password" placeholder="Nhập mật khẩu">
        </div>
        <button type="submit">Đăng nhập</button>
    </form>
</div>

</body>
</html>
