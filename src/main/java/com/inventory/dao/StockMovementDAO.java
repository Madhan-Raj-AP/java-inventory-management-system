
package com.inventory.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.inventory.model.StockMovement;
import com.inventory.util.DBConnection;

public class StockMovementDAO {

    // Add stock movement record
    public boolean addMovement(int productId, String movementType, int quantity) {

        String sql = "INSERT INTO stock_movements "
                + "(product_id, movement_type, quantity) "
                + "VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, productId);
            statement.setString(2, movementType);
            statement.setInt(3, quantity);

            int rows = statement.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            System.out.println("Error recording stock movement!");
            e.printStackTrace();

            return false;
        }
    }

public boolean addMovement(Connection connection,
        int productId, String movementType, int quantity)
        throws SQLException {

    String sql = "INSERT INTO stock_movements "
            + "(product_id, movement_type, quantity) "
            + "VALUES (?, ?, ?)";

    try (PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, productId);
        statement.setString(2, movementType);
        statement.setInt(3, quantity);

        int rows = statement.executeUpdate();

        return rows > 0;
    }
}


    // Retrieve all stock movement records
    public List<StockMovement> getAllMovements() {

        List<StockMovement> movements = new ArrayList<>();

        String sql = "SELECT * FROM stock_movements ORDER BY movement_date DESC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                String date = resultSet.getTimestamp("movement_date").toString();

                StockMovement movement = new StockMovement(
                        resultSet.getInt("id"),
                        resultSet.getInt("product_id"),
                        resultSet.getString("movement_type"),
                        resultSet.getInt("quantity"),
                        date
                );

                movements.add(movement);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving stock movement history!");
            e.printStackTrace();
        }

        return movements;
    }
}
