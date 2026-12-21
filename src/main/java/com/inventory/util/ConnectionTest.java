package com.inventory.util;

import java.sql.Connection;
import com.inventory.util.DBConnection;

public class ConnectionTest {

    public static void main(String[] args) {

        System.out.println("Testing database connection...");

        Connection connection = DBConnection.getConnection();

        if (connection != null) {
            System.out.println("Java and MariaDB are connected!");

            try {
                connection.close();
                System.out.println("Database connection closed.");

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            System.out.println("Connection unsuccessful!");
        }
    }
}
