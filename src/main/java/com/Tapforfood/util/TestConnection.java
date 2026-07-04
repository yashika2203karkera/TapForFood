package com.Tapforfood.util;
 
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
 
public class TestConnection {
 
    public static void main(String[] args) {
 
        try {
            Connection conn = DBConnection.getConnection();
 
            if (conn != null) {
                System.out.println("Test Successful 🎉");
                DatabaseMetaData dbmd = conn.getMetaData();
                try (ResultSet rs = dbmd.getTables(null, null, "%", new String[]{"TABLE"})) {
                    while (rs.next()) {
                        System.out.println("Table in database: " + rs.getString("TABLE_NAME"));
                    }
                }
            } else {
                System.out.println("Test Failed ❌");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}