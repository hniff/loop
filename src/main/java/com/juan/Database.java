package com.juan;

import java.sql.SQLException;
import java.sql.*;

public class Database {
    
    static final String DB_URL = "jdbc:mysql://localhost:3306/gamedb";
    static final String DB_USER = "root";
    static final String DB_PASS = "";
    static Connection conn;
    static Statement stmt;
    static ResultSet rs;

    public void connect() {
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            stmt = conn.createStatement();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

}
