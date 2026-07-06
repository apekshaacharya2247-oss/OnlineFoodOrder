package com.foodorder.Test;



import java.sql.Connection;
import com.foodorder.DBUtil.DBConnection;



public class ConnectionTest {

    public static void main(String[] args) {

        // Call the getConnection() method
        Connection connection = DBConnection.getConnection();

        // Check whether the connection is successful
        if (connection != null) {

            System.out.println("Connection Test Passed.");

        } else {

            System.out.println("Connection Test Failed");
        }
    
 
}
}