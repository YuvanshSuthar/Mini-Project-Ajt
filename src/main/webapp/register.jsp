<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
    <style>
        body { font-family: Arial; background: #f5f6fa; padding: 40px; }
        .form-box {
            width: 400px; padding: 20px; margin: auto;
            background: white; border-radius: 10px;
            box-shadow: 0px 0px 10px gray;
        }
        input {
            width: 95%; padding: 10px; margin: 10px 0;
            border-radius: 5px; border: 1px solid #ccc;
        }
        button {
            background: #28a745; color: white; padding: 10px;
            border: none; width: 100%; border-radius: 5px;
            font-size: 18px;
        }
        button:hover { background: #218838; }
    </style>
</head>
<body>

<div class="form-box">
    <h2>Register Student</h2>
    <form action="StudentServlet" method="post">
        <input type="text" name="name" placeholder="Full Name" required />
        <input type="text" name="email" placeholder="Email" required />
        <input type="text" name="course" placeholder="Course Name" required />
        <button type="submit">Register</button>
    </form>
</div>

</body>
</html>
