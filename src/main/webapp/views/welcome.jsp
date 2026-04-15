<%@ page language="java" contentType="text/html; charset=UTF-8"%>

 <!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome Page</title>

<style>
    body {
        margin: 0;
        padding: 0;
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #4facfe, #00f2fe);
        text-align: center;
    }

    .container {
        margin-top: 80px;
        background: white;
        padding: 40px;
        border-radius: 15px;
        width: 60%;
        margin-left: auto;
        margin-right: auto;
        box-shadow: 0px 5px 15px rgba(0,0,0,0.2);
    }

    h1 {
        color: white;
        background: #ff4b2b;
        padding: 15px;
        border-radius: 10px;
    }

    h2 {
        color: #333;
        margin-top: 20px;
    }

    h3 {
        color: #666;
        margin-top: 10px;
    }

    .highlight {
        color: #ff4b2b;
        font-weight: bold;
    }
</style>

</head>

<body>

<div class="container">

    <h1>Welcome Page 👋</h1>

    <h2>Hello, <span class="highlight">${message}</span></h2>

    <h2>Name: <span class="highlight">${names}</span></h2>

    <h3>Student course Info: <span class="highlight">${studen}</span></h3>

</div>

</body>
</html>
```
