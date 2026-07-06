<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Signup</title>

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
    background-color:green;
    color:white;
    border:none;
    cursor:pointer;

}

button:hover{

    background-color:darkgreen;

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

<h2>User Signup</h2>

<!--
This form sends all the user details
to SignupServlet using POST method.
-->

<form action="signup" method="post">

    <!-- Full Name -->
    <label>Full Name</label>
    <input type="text"
           name="fullName"
           placeholder="Enter Full Name"
           required>

    <!-- Email -->
    <label>Email</label>
    <input type="email"
           name="email"
           placeholder="Enter Email"
           required>

    <!-- Phone -->
    <label>Phone Number</label>
    <input type="text"
           name="phone"
           placeholder="Enter Phone Number"
           required>

    <!-- Password -->
    <label>Password</label>
    <input type="password"
           name="password"
           placeholder="Enter Password"
           required>

    <!-- Address -->
    <label>Address</label>
    <input type="text"
           name="address"
           placeholder="Enter Address"
           required>

    <!-- Signup Button -->
    <button type="submit">
        Signup
    </button>

</form>

<br>

<p>

Already have an account?

<a href="login.jsp">

Login Here

</a>

</p>

</div>

</body>
</html>