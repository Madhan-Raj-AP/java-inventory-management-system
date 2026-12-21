package com.inventory.service;

import java.util.List;


import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;
import com.inventory.dao.StockMovementDAO;
import com.inventory.model.StockMovement;
import java.sql.Connection;
import java.sql.SQLException;
import com.inventory.util.DBConnection;

public class InventoryService {

    private ProductDAO productDAO;
    private StockMovementDAO movementDAO;

    public InventoryService() {
        productDAO = new ProductDAO();
        movementDAO = new StockMovementDAO();
    }

    public boolean addProduct(Product product) {
        return productDAO.addProduct(product);
    }

    public List<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }

    public Product getProductById(int id) {
        return productDAO.getProductById(id);
    }

    public boolean updateProduct(Product product) {
        return productDAO.updateProduct(product);
    }

    public boolean deleteProduct(int id) {
        return productDAO.deleteProduct(id);
    }

public boolean stockIn(int productId, int quantity) {

    if (quantity <= 0) {
        System.out.println("Quantity must be greater than zero!");
        return false;
    }

    Product product = productDAO.getProductById(productId);

    if (product == null) {
        System.out.println("Product not found!");
        return false;
    }

    int newQuantity = product.getQuantity() + quantity;
    product.setQuantity(newQuantity);

    try (Connection connection = DBConnection.getConnection()) {

        if (connection == null) {
            return false;
        }

        connection.setAutoCommit(false);

        try {

            boolean updated =
                    productDAO.updateProduct(connection, product);

            if (!updated) {
                connection.rollback();
                System.out.println("Product update failed!");
                return false;
            }

            boolean recorded = movementDAO.addMovement(
                    connection, productId, "IN", quantity);

            if (!recorded) {
                connection.rollback();
                System.out.println("Stock movement recording failed!");
                return false;
            }

            connection.commit();

            System.out.println("Stock In recorded successfully!");
            return true;

        } catch (SQLException e) {

            connection.rollback();

            System.out.println("Stock In transaction failed!");
            e.printStackTrace();

            return false;
        }

    } catch (SQLException e) {

        System.out.println("Database transaction error!");
        e.printStackTrace();

        return false;
    }
}


public boolean stockOut(int productId, int quantity) {

    if (quantity <= 0) {
        System.out.println("Quantity must be greater than zero!");
        return false;
    }

    Product product = productDAO.getProductById(productId);

    if (product == null) {
        System.out.println("Product not found!");
        return false;
    }

    if (product.getQuantity() < quantity) {
        System.out.println("Insufficient stock!");
        return false;
    }

    int newQuantity = product.getQuantity() - quantity;
    product.setQuantity(newQuantity);

    try (Connection connection = DBConnection.getConnection()) {

        if (connection == null) {
            return false;
        }

        connection.setAutoCommit(false);

        try {

            boolean updated =
                    productDAO.updateProduct(connection, product);

            if (!updated) {
                connection.rollback();
                System.out.println("Product update failed!");
                return false;
            }

            boolean recorded = movementDAO.addMovement(
                    connection, productId, "OUT", quantity);

            if (!recorded) {
                connection.rollback();
                System.out.println("Stock movement recording failed!");
                return false;
            }

            connection.commit();

            System.out.println("Stock Out recorded successfully!");
            return true;

        } catch (SQLException e) {

            connection.rollback();

            System.out.println("Stock Out transaction failed!");
            e.printStackTrace();

            return false;
        }

    } catch (SQLException e) {

        System.out.println("Database transaction error!");
        e.printStackTrace();

        return false;
    }
}

    public List<Product> getLowStockProducts() {

        List<Product> products = productDAO.getAllProducts();

        List<Product> lowStockProducts = new java.util.ArrayList<>();

        for (Product product : products) {

            if (product.getQuantity() <= product.getMinStock()) {
                lowStockProducts.add(product);
            }
        }

        return lowStockProducts;
    }
    public List<StockMovement> getStockMovementHistory() {

        return movementDAO.getAllMovements();

    }
}