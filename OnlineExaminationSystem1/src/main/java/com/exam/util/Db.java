package com.exam.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Db {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/online_exam1",
                "root",
                "Yuvi2006"
            );

        } catch(Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}