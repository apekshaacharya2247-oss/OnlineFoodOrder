package com.foodorder.DBUtil;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection con = null;

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
            	    "jdbc:mysql://localhost:3306/food_order",
            	    "root",
            	    "root"
            	);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Connection established: + con ");
        return con;
    }
}