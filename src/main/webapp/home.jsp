<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.foodorder.model.Restaurant"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Online Food Order</title>

<link rel="stylesheet" href="css/style.css">

<style>

body{
    margin:0;
    padding:0;
    font-family:Arial, Helvetica, sans-serif;
    background:#f5f5f5;
}

.title{
    background:#ff6600;
    color:white;
    text-align:center;
    padding:20px;
    margin:0;
}

.container{
    width:90%;
    margin:30px auto;

    display:flex;
    flex-wrap:wrap;
    justify-content:center;
    gap:20px;
}

.card{
    width:280px;
    background:white;
    border-radius:10px;
    box-shadow:0 0 10px gray;
    overflow:hidden;
}

.card img{
    width:100%;
    height:180px;
    object-fit:cover;
}

.card-body{
    padding:15px;
}

.card-body h2{
    margin-top:0;
}

.card-body p{
    margin:8px 0;
}

.button{
    display:inline-block;
    padding:10px 18px;
    background:#ff6600;
    color:white;
    text-decoration:none;
    border-radius:5px;
}

.button:hover{
    background:#e65c00;
}

.message{
    text-align:center;
    font-size:28px;
    margin-top:40px;
}

</style>

</head>

<body>

<h1 class="title">Online Food Order</h1>

<div class="container">

<%

List<Restaurant> restaurantList =
(List<Restaurant>)request.getAttribute("restaurantList");

if(restaurantList != null && !restaurantList.isEmpty()){

    for(Restaurant restaurant : restaurantList){

%>

<div class="card">

    <img src="images/restaurants/<%=restaurant.getImageUrl()%>"
         alt="<%=restaurant.getRestaurantName()%>">

    <div class="card-body">

        <h2><%=restaurant.getRestaurantName()%></h2>

        <p><b>Cuisine :</b> <%=restaurant.getCuisine()%></p>

        <p><b>Address :</b> <%=restaurant.getAddress()%></p>

        <p><b>Phone :</b> <%=restaurant.getPhone()%></p>

        <p><b>Rating :</b> ⭐ <%=restaurant.getRating()%></p>

        <a href="menu?restaurantId=<%=restaurant.getRestaurantId()%>"
           class="button">
           View Menu
        </a>

    </div>

</div>

<%

    }

}
else{

%>

<div class="message">

    <h2>No Restaurants Available.</h2>

</div>

<%

}

%>

</div>

</body>
</html>