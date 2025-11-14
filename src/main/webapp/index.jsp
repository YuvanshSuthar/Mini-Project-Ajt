<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Course Registration Portal</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f2f2;
            padding: 40px;
        }
        .box {
            background: white;
            width: 400px;
            margin: auto;
            padding: 25px;
            text-align: center;
            border-radius: 10px;
            box-shadow: 0px 0px 10px gray;
        }
        a.button {
            font-size: 18px;
            padding: 10px 20px;
            background: #007bff;
            color: white;
            border-radius: 5px;
            text-decoration: none;
        }
        a.button:hover {
            background: #0056b3;
        }
    </style>
</head>
<body>
    <div class="box">
        <h2>Welcome to Course Registration Portal</h2>
        <p>Click below to register new student</p>

        <a href="register.jsp" class="button">Register Student</a>
    </div>
</body>
</html>
