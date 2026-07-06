<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Order Successful</title>

<style>

body{

    font-family:Arial;
    background:#f5f5f5;
    text-align:center;
    margin-top:100px;

}

.box{

    width:500px;
    margin:auto;
    background:white;
    padding:40px;
    border-radius:10px;
    box-shadow:0 0 10px gray;

}

a{

    text-decoration:none;
    background:#ff6600;
    color:white;
    padding:10px 20px;
    border-radius:5px;

}

</style>

</head>

<body>

<div class="box">

<h1>🎉 Order Placed Successfully!</h1>

<h3>Your Order ID :
<%= request.getParameter("orderId") %>
</h3>

<br>

<a href="restaurants">Order Again</a>

</div>

</body>
</html>