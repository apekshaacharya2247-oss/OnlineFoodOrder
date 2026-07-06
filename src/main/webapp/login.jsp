<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>User Login</title>

<style>

body{

    font-family: Arial, sans-serif;
    background-color:#f2f2f2;

}

.container{

    width:400px;
    margin:auto;
    margin-top:60px;
    background:white;
    padding:20px;
    border-radius:10px;

}

h2{

    text-align:center;

}

input{

    width:100%;
    padding:10px;
    margin-top:8px;
    margin-bottom:15px;

}

button{

    width:100%;
    padding:10px;
    background-color:blue;
    color:white;
    border:none;
    cursor:pointer;

}

button:hover{

    background-color:darkblue;

}

p{

    text-align:center;

}

a{

    text-decoration:none;

}

</style>

</head>

<body>

<div class="container">

<h2>User Login</h2>

<!--
This form sends login details
to LoginServlet.
-->

<form action="login" method="post">

    <!-- Email -->

    <label>Email</label>

    <input
        type="email"
        name="email"
        placeholder="Enter Email"
        required>

    <!-- Password -->

    <label>Password</label>

    <input
        type="password"
        name="password"
        placeholder="Enter Password"
        required>

    <!-- Login Button -->

    <button type="submit">

        Login

    </button>

</form>

<br>

<p>

Don't have an account?

<a href="signup.jsp">

Signup Here

</a>

</p>

</div>

</body>
</html>