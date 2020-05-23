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
import java.util.ArrayList;

/**
 *
 * @author xavier
 */
public class InsertSQL {
    
    ConnSQL conn = new ConnSQL();
    
    public void ENTER(long n1, String str2, Timestamp time3, String type) throws SQLException, Exception {

        conn.ConnSQL();
        // Insert some data into table.
        int nRowsInserted = 0;
        System.out.println("********* HERE1");///////

        PreparedStatement preparedStatement = conn.connection.prepareStatement("UPDATE current SET uid = ?, plate = ?, entrytime = ? WHERE uid IS NULL AND type =? ORDER BY sid LIMIT 1; "); 
        System.out.println("********* HERE2");///////

        preparedStatement.setLong(1, n1);
        preparedStatement.setString(2, str2);
        preparedStatement.setTimestamp(3, time3);
        preparedStatement.setString(4, type);

        nRowsInserted += preparedStatement.executeUpdate();
        
        conn.connection.close();
        preparedStatement.close();
        
         //NOTE No need to commit all changes to database, as auto-commit is enabled by default.

    }
    
    public void EXIT(String plate, Timestamp leavetime) throws SQLException, Exception {
        conn.ConnSQL();
        // Insert some data into table.
        int nRowsInserted = 0;

        PreparedStatement preparedStatement = conn.connection.prepareStatement("UPDATE current SET leavetime = ? where plate = ?;");
        preparedStatement.setTimestamp(1, leavetime);
        preparedStatement.setString(2, plate);
        nRowsInserted += preparedStatement.executeUpdate();
        System.out.println(String.format("Inserted %d row(s) of data.", nRowsInserted));
        
        preparedStatement = conn.connection.prepareStatement("INSERT INTO history (uid, plate, entrytime, leavetime, comment) "
                + "SELECT uid, plate, entrytime, leavetime, comment FROM current WHERE plate = ?;");
        preparedStatement.setString(1, plate);
        nRowsInserted += preparedStatement.executeUpdate();

        preparedStatement = conn.connection.prepareStatement("UPDATE current SET uid = null , plate = null, "
                + "entrytime = null, leavetime =null, comment=null WHERE plate = ?;");
        preparedStatement.setString(1, plate);
        nRowsInserted += preparedStatement.executeUpdate();

        preparedStatement.close();
        conn.connection.close();
    }
    
        public void SWAP(String plate1, String plate2) throws SQLException, Exception {
        conn.ConnSQL();
        // Insert some data into table.
        int nRowsInserted = 0;

        PreparedStatement preparedStatement = conn.connection.prepareStatement("SELECT * FROM current  where plate = ?;");
        
        preparedStatement.setString(1, plate1);
        ResultSet rs1 = preparedStatement.executeQuery();
        int s1 = 0, s2 = 0;
        long u1 = 0, u2 = 0;
        Timestamp ent1 = null, ent2= null;
        String com1 = null, com2 = null;
        while (rs1.next()) {
             s1 = rs1.getInt("sid");
             
             System.out.println();
            //String p1 = rs1.getString("plate");
             u1 = rs1.getLong("uid");
             ent1 = rs1.getTimestamp("entrytime");
             com1 = rs1.getString("comment");
             
        }
        preparedStatement = conn.connection.prepareStatement("SELECT * FROM current  where plate = ?;");
        preparedStatement.setString(1, plate2);
        ResultSet rs2 = preparedStatement.executeQuery();
        while (rs2.next()) {
             s2 = rs2.getInt("sid");
            //String p2 = rs2.getString("plate");
             u2 = rs2.getLong("uid");
             ent2 = rs2.getTimestamp("entrytime");
             com2 = rs2.getString("comment");

        }
        preparedStatement = conn.connection.prepareStatement("UPDATE current SET uid = ?, plate = ?, entrytime = ?, comment = ? WHERE sid = ? "); 
        preparedStatement.setLong(1, u1);
        preparedStatement.setString(2, plate1);
        preparedStatement.setTimestamp(3, ent1);
        preparedStatement.setString(4, com1);
        preparedStatement.setInt(5, s2);
        nRowsInserted += preparedStatement.executeUpdate();
        
        preparedStatement = conn.connection.prepareStatement("UPDATE current SET uid = ?, plate = ?, entrytime = ?, comment = ? WHERE sid = ? "); 
        preparedStatement.setLong(1, u2);
        preparedStatement.setString(2, plate2);
        preparedStatement.setTimestamp(3, ent2);
        preparedStatement.setString(4, com2);
        preparedStatement.setInt(5, s1);
        nRowsInserted += preparedStatement.executeUpdate();
        
        

        preparedStatement.close();
        conn.connection.close();
    }
    
    
    public void INITIALIZE(ArrayList<ArrayList<Object>> arr) throws SQLException, Exception {

        conn.ConnSQL();
        // Insert some data into table.
        int nRowsInserted = 0;
        
        // Drop previous table of same name if one exists.
        Statement statement = conn.connection.createStatement();
        statement.execute("DROP TABLE IF EXISTS current;");
        System.out.println("Finished dropping table (if existed).");

        // Create table.
//        statement.execute("CREATE TABLE current (id SERIAL PRIMARY KEY, uid bigint(15), sid int(5),type varchar(10), "
//                + "plate varchar(10), entrytime timestamp(6), leavetime timestamp(6),comment longtext);");

        statement.execute("CREATE TABLE current (sid INT(5) PRIMARY KEY, uid BIGINT(15),type VARCHAR(10), " ////////////////////////////// COULD have ERROR SINCE UPDATING TEXT
                + "plate VARCHAR(10), entrytime TIMESTAMP(6), leavetime TIMESTAMP(6),comment LONGTEXT);");
        
        System.out.println("Created current.");

        statement.execute("CREATE TABLE IF NOT EXISTS history (uid BIGINT(15), plate VARCHAR(10), "
                + "entrytime TIMESTAMP(6), leavetime TIMESTAMP(6), comment LONGTEXT);");

        System.out.println("Created history.");
        
        // Insert some data into table.
        PreparedStatement preparedStatement = conn.connection.prepareStatement("INSERT INTO current (sid, type) VALUES ( ?, ?);");
//        System.out.println("********* ARR SIZE" + arr.size());///////

        for (int i = 0; i < arr.size();i++) {
            //preparedStatement.setInt(1,(int)arr.get(i).get(0));
            preparedStatement.setInt(1,(int)arr.get(i).get(1));
            preparedStatement.setString(2,(String)arr.get(i).get(2));
            nRowsInserted += preparedStatement.executeUpdate();
            System.out.println("********* AFTER" + i + " BATCH");/////////
        }        
        
        System.out.println(String.format("Inserted %d row(s) of data.", nRowsInserted));
        preparedStatement.close();
        conn.connection.close();

    }
    
}
