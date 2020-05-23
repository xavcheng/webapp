/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author xavier
 */
public class UpdateSQL {
    ConnSQL conn = new ConnSQL();
    
//        public void createTable (int totalspots) throws SQLException {
//        try {
//            conn.ConnSQL();
//            } catch (Exception ex) {
//                Logger.getLogger(UseSQL.class.getName()).log(Level.SEVERE, null, ex);
//                System.out.println("**************fail to connect @ UseSQL*********");
//            }
//
//        conn.ConnSQL();
//        // Insert some data into table.
//        int nRowsInserted = 0;
//        
//        // Drop previous table of same name if one exists.
//        Statement statement = conn.connection.createStatement();
//        statement.execute("DROP TABLE IF EXISTS inventory;");
//        System.out.println("Initialized.");
//
//        // Create table.
//        statement.execute("CREATE table CURRENT (id serial primary key, uid bigint(8) primary key, space int(5) ,plate varchar(10), "
//                + "entrytime TIMESTAMP(6), leavetime TIMESTAMP(6), citation CHAR(1)");
//
//        System.out.println("Created table.");
//        
//        // Insert some data into table.
//        PreparedStatement preparedStatement = conn.connection.prepareStatement("INSERT INTO inventory (name, quantity) VALUES (?, ?);");
//        preparedStatement.setString(1, "banana");
//        preparedStatement.setInt(2, 150);
//        nRowsInserted += preparedStatement.executeUpdate();
//
//        preparedStatement.setString(1, "orange");
//        preparedStatement.setInt(2, 154);
//        nRowsInserted += preparedStatement.executeUpdate();
//
//        preparedStatement.setString(1, "apple");
//        preparedStatement.setInt(2, 100);
//        nRowsInserted += preparedStatement.executeUpdate();
//        System.out.println(String.format("Inserted %d row(s) of data.", nRowsInserted));
//
//            conn.connection.close();
//    }
//        
//
//        }
    
    
    public void UpdateSQL(long n, Timestamp time) throws SQLException, Exception {
        
        conn.ConnSQL();
        // Modify some data in table.
        int nRowsUpdated = 0;
        PreparedStatement preparedStatement = conn.connection.prepareStatement("UPDATE table1 SET leavetime = ? WHERE uid = ?;");
        preparedStatement.setLong(2, n);
        preparedStatement.setTimestamp(1, time);

        nRowsUpdated += preparedStatement.executeUpdate();
        System.out.println(String.format("Updated %d row(s) of data.", nRowsUpdated));

        // NOTE No need to commit all changes to database, as auto-commit is enabled by default.
    }
        public void UpdateSQL(long n1, long n2) throws SQLException, Exception {
        
        conn.ConnSQL();
        // Modify some data in table.
        int nRowsUpdated = 0;
        
        PreparedStatement preparedStatement = conn.connection.prepareStatement("SELECT space FROM table1 WHERE uid = ? or uid = ?");
        preparedStatement.setLong(1, n1);
        preparedStatement.setLong(2, n2);

        //long result = preparedStatement_n.executeUpdate();
        ResultSet rs = preparedStatement.executeQuery();
        
//        System.out.println(rs);
        
        rs.next();
        int rs1 = rs.getInt(1);
        
//        System.out.println(rs1);
        rs.next();

        int rs2 = rs.getInt(1);

//        System.out.println(rs2);

        preparedStatement = conn.connection.prepareStatement("UPDATE table1 SET space = ? WHERE uid = ? ;");
        preparedStatement.setLong(1, rs2);
        preparedStatement.setLong(2, n1);
        
        nRowsUpdated += preparedStatement.executeUpdate();
        
        preparedStatement = conn.connection.prepareStatement("UPDATE table1 SET space = ? WHERE uid = ? ;");
        preparedStatement.setLong(1, rs1);
        preparedStatement.setLong(2, n2);

        nRowsUpdated += preparedStatement.executeUpdate();
        System.out.println(String.format("Updated %d row(s) of data.", nRowsUpdated));

        // NOTE No need to commit all changes to database, as auto-commit is enabled by default.

    }
}
