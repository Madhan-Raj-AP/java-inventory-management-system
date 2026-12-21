
package com.inventory.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.inventory.model.Product;
import com.inventory.util.DBConnection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

	public boolean addProduct(Product product) {

        String sql = "INSERT INTO products "
                + "(name, category, price, quantity, min_stock) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, product.getName());
            statement.setString(2, product.getCategory());
            statement.setBigDecimal(3, product.getPrice());
            statement.setInt(4, product.getQuantity());
            statement.setInt(5, product.getMinStock());

            int rows = statement.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error adding product!");
            e.printStackTrace();
            return false;
        }
    }
    public List<Product> getAllProducts() {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Product product = new Product(
                    resultSet.getInt("id"),
                    resultSet.getString("name"),
                    resultSet.getString("category"),
                    resultSet.getBigDecimal("price"),
                    resultSet.getInt("quantity"),
                    resultSet.getInt("min_stock")
                );

                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving products!");
            e.printStackTrace();
        }

        return products;
    }

public Product getProductById(int id) {

    String sql = "SELECT * FROM products WHERE id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, id);

        try (ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {

                return new Product(
                    resultSet.getInt("id"),
                    resultSet.getString("name"),
                    resultSet.getString("category"),
                    resultSet.getBigDecimal("price"),
                    resultSet.getInt("quantity"),
                    resultSet.getInt("min_stock")
                );
            }
        }

    } catch (SQLException e) {
        System.out.println("Error searching product!");
        e.printStackTrace();
    }

    return null;
}

public boolean updateProduct(Product product) {

    String sql = "UPDATE products SET name = ?, category = ?, "
            + "price = ?, quantity = ?, min_stock = ? WHERE id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, product.getName());
        statement.setString(2, product.getCategory());
        statement.setBigDecimal(3, product.getPrice());
        statement.setInt(4, product.getQuantity());
        statement.setInt(5, product.getMinStock());
        statement.setInt(6, product.getId());

        int rows = statement.executeUpdate();

        return rows > 0;

    } catch (SQLException e) {
        System.out.println("Error updating product!");
        e.printStackTrace();
        return false;
    }
}

public boolean updateProduct(Connection connection, Product product)
        throws SQLException {

    String sql = "UPDATE products SET name = ?, category = ?, "
            + "price = ?, quantity = ?, min_stock = ? WHERE id = ?";

    try (PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, product.getName());
        statement.setString(2, product.getCategory());
        statement.setBigDecimal(3, product.getPrice());
        statement.setInt(4, product.getQuantity());
        statement.setInt(5, product.getMinStock());
        statement.setInt(6, product.getId());

        int rows = statement.executeUpdate();

        return rows > 0;
    }
}


public boolean deleteProduct(int id) {

    String sql = "DELETE FROM products WHERE id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, id);

        int rows = statement.executeUpdate();

        return rows > 0;

    } catch (SQLException e) {
        System.out.println("Error deleting product!");
        e.printStackTrace();
        return false;
    }
}


}
