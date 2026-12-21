package com.inventory;

import java.math.BigDecimal;
import java.util.List;

import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;

public class ProductTest {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product product = new Product(
            0,
            "Keyboard",
            "Electronics",
            new BigDecimal("750.00"),
            20,
            5
        );

        boolean added = dao.addProduct(product);

        if (added) {
            System.out.println("Product added successfully!");
        } else {
            System.out.println("Product was not added.");
        }

        List<Product> products = dao.getAllProducts();

        System.out.println("\n--- Product List ---");

        for (Product p : products) {
            System.out.println(
                p.getId() + " | " +
                p.getName() + " | " +
                p.getCategory() + " | " +
                p.getPrice() + " | " +
                p.getQuantity()
            );
        }
        System.out.println("\n--- Search Product ---");

        Product searchedProduct = dao.getProductById(1);

        if (searchedProduct != null) {
            System.out.println("Product Found!");
            System.out.println("ID: " + searchedProduct.getId());
            System.out.println("Name: " + searchedProduct.getName());
            System.out.println("Category: " + searchedProduct.getCategory());
            System.out.println("Price: " + searchedProduct.getPrice());
            System.out.println("Quantity: " + searchedProduct.getQuantity());
        } else {
            System.out.println("Product not found!");
        }
        System.out.println("\n--- Update Product ---");

        Product updateProduct = dao.getProductById(1);

        if (updateProduct != null) {

            updateProduct.setPrice(new BigDecimal("900.00"));
            updateProduct.setQuantity(30);

            boolean updated = dao.updateProduct(updateProduct);

            if (updated) {
                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Product update failed!");
            }
        }
        System.out.println("\n--- Delete Product ---");

        boolean deleted = dao.deleteProduct(4);

        if (deleted) {
            System.out.println("Product deleted successfully!");
        } else {
            System.out.println("Product deletion failed!");
        }
        }
}