<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    // Step 1 : Invalidate the current session
    session.invalidate();

    // Step 2 : Redirect the user to Login Page
    response.sendRedirect("login.jsp");
%>