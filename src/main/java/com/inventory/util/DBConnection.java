
package com.inventory.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            System.getenv("INVENTORY_DB_URL");

    private static final String USER =
            System.getenv("INVENTORY_DB_USER");

    private static final String PASSWORD =
            System.getenv("INVENTORY_DB_PASSWORD");

    public static Connection getConnection() {

        if (URL == null || USER == null || PASSWORD == null) {
            System.out.println("Database configuration is missing!");
            return null;
        }

        try {
            Connection connection =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database connected successfully!");

            return connection;

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();

            return null;
        }
    }
}
