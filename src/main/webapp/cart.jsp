<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.*, com.foodorder.model.Cart" %>
<%@ page session="true" %>

<%
    List<Cart> cartList = (List<Cart>) session.getAttribute("cart");
    double grandTotal = 0;
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Your Cart</title>

<link rel="stylesheet" href="css/cart.css">

</head>

<body>

<h2 align="center">Your Cart</h2>

<table border="1" width="80%" align="center">

    <tr>
        <th>Item Name</th>
        <th>Price</th>
        <th>Quantity</th>
        <th>Total</th>
        <th>Update</th>
        <th>Delete</th>
    </tr>

<%

if(cartList != null && !cartList.isEmpty()){

    for(Cart item : cartList){

        double total = item.getPrice() * item.getQuantity();

        grandTotal += total;

%>

<tr>

    <td><%= item.getItemName() %></td>

    <td>&#8377; <%= String.format("%.2f", item.getPrice()) %></td>

    <td><%= item.getQuantity() %></td>

    <td>&#8377; <%= String.format("%.2f", total) %></td>

    <td>

        <form action="UpdateCartServlet" method="post">

            <input type="hidden"
                   name="menuId"
                   value="<%= item.getMenuId() %>">

            <input type="number"
                   name="quantity"
                   value="<%= item.getQuantity() %>"
                   min="1">

            <button type="submit">
                Update
            </button>

        </form>

    </td>

    <td>

        <a href="DeleteCartServlet?menuId=<%= item.getMenuId() %>">
            Delete
        </a>

    </td>

</tr>

<%

    }

}
else{

%>

<tr>

    <td colspan="6" align="center">

        Your Cart is Empty

    </td>

</tr>

<%

}

%>

</table>

<br>

<h2 align="center">

Grand Total :
&#8377;
<%= String.format("%.2f", grandTotal) %>

</h2>

<br>

<div align="center">

    <a href="checkout.jsp">

        <button>

            Checkout

        </button>

    </a>

</div>

</body>
</html>