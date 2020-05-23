package com.mycompany;

import java.sql.*;
import java.util.Properties;

public class ConnSQL {
    
    // Initialize connection variables.	
//    String host = "xavcs.mysql.database.azure.com";
//    String database = "parkinglot";
//    String timezone = "PST";
//    String user = "Xavier@xavcs";
//    String password = "Hk131211";
    
    String host = "localhost:3306";
    String database = "parkinglot";
    String timezone = "PST";
    String user = "root";
    String password = "root";

    Connection connection = null;
    
    public void ConnSQL()  throws Exception {

        // Initialize connection object

        try {
            String url = String.format("jdbc:mysql://%s/%s", host, database);

            // Set connection properties.
            Properties properties = new Properties();
            properties.setProperty("serverTimezone", timezone);
            properties.setProperty("user", user);
            properties.setProperty("password", password);
//            properties.setProperty("useSSL", "true");
//            properties.setProperty("verifyServerCertificate", "true");
//            properties.setProperty("requireSSL", "false");

            // get connection
                        Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(url, properties);
            
            
        }
        catch (SQLException e) {
            throw new SQLException("Failed to create connection to database. EXCEPTION", e);
        }
        
        if (connection != null) {
            System.out.println("Successfully created connection to database.");
        }
        else {
                System.out.println("Failed to create connection to database. NULL");
        }
        System.out.println("Execution finished. FROM: ConnSQL.java");
        
    }
 
}
