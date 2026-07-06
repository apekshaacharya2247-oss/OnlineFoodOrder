<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.foodorder.model.Menu"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Restaurant Menu</title>

<link rel="stylesheet" href="css/menu.css">

</head>

<body>

<h1 class="title">
    Restaurant Menu
</h1>

<div class="container">

<%

List<Menu> menuList = (List<Menu>) request.getAttribute("menuList");

if(menuList != null && !menuList.isEmpty()){

    for(Menu menu : menuList){

%>

    <div class="card">

        <!-- Menu Image -->
        <img src="<%=request.getContextPath()%>/images/menu/<%=menu.getImageUrl()%>"
             alt="<%=menu.getItemName()%>">

        <!-- Item Name -->
        <h2>
            <%=menu.getItemName()%>
        </h2>

        <!-- Description -->
        <p>
            <%=menu.getDescription()%>
        </p>

        <!-- Price -->
        <h3>
            ₹ <%=menu.getPrice()%>
        </h3>

        <!-- Category -->
        <p>
            <b>Category :</b>
            <%=menu.getCategory()%>
        </p>

        <!-- Add To Cart Form -->
        <form action="AddToCartServlet" method="post">

            <input type="hidden"
                   name="menuId"
                   value="<%=menu.getMenuId()%>">

            <input type="hidden"
                   name="itemName"
                   value="<%=menu.getItemName()%>">

            <input type="hidden"
                   name="price"
                   value="<%=menu.getPrice()%>">

            <input type="hidden"
                   name="imageUrl"
                   value="<%=menu.getImageUrl()%>">

            <button type="submit" class="btn">

                Add To Cart

            </button>

        </form>

    </div>

<%

    }

}
else{

%>

<h2 style="text-align:center; color:red;">

    No Menu Items Available

</h2>

<%

}

%>

</div>

</body>

</html>