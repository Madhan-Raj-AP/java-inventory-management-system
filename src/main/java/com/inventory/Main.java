
package com.inventory;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import com.inventory.model.Product;
import com.inventory.model.StockMovement;
import com.inventory.service.InventoryService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        InventoryService service = new InventoryService();

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("   INVENTORY MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Stock In");
            System.out.println("7. Stock Out");
            System.out.println("8. View Low Stock Products");
            System.out.println("9. View Stock Movement History");
            System.out.println("0. Exit");
            System.out.print("\nEnter your choice: ");

            choice = readInt(scanner, "");

            switch (choice) {


case 1:

    String name = readText(scanner, "Enter product name: ");

    String category = readText(scanner, "Enter category: ");

    BigDecimal price = readBigDecimal(
            scanner, "Enter price: ");

    int quantity = readInt(
            scanner, "Enter quantity: ");

    int minStock = readInt(
            scanner, "Enter minimum stock: ");

    if (price.compareTo(BigDecimal.ZERO) <= 0) {
        System.out.println("Price must be greater than zero!");
        break;
    }

    if (quantity < 0 || minStock < 0) {
        System.out.println("Quantity and minimum stock cannot be negative!");
        break;
    }

    Product product = new Product(
            0, name, category, price, quantity, minStock);

    if (service.addProduct(product)) {
        System.out.println("Product added successfully!");
    } else {
        System.out.println("Product addition failed!");
    }

    break;

                case 2:

                    List<Product> products = service.getAllProducts();

                    System.out.println("\n--- Product List ---");

                    if (products.isEmpty()) {
                        System.out.println("No products found.");
                    } else {
                        for (Product p : products) {
                            System.out.println(
                                    p.getId() + " | " +
                                    p.getName() + " | " +
                                    p.getCategory() + " | " +
                                    p.getPrice() + " | " +
                                    p.getQuantity() + " | " +
                                    p.getMinStock());
                        }
                    }

                    break;


case 3:

    int searchId = readInt(scanner, "Enter product ID: ");

    if (searchId <= 0) {
        System.out.println("Product ID must be greater than zero!");
        break;
    }

    Product searched = service.getProductById(searchId);

    if (searched != null) {
        System.out.println("Product Found!");
        System.out.println("Name: " + searched.getName());
        System.out.println("Category: " + searched.getCategory());
        System.out.println("Price: " + searched.getPrice());
        System.out.println("Quantity: " + searched.getQuantity());
        System.out.println("Minimum Stock: " + searched.getMinStock());
    } else {
        System.out.println("Product not found!");
    }

    break;


case 4:

    int updateId = readInt(
            scanner, "Enter product ID to update: ");

    if (updateId <= 0) {
        System.out.println("Product ID must be greater than zero!");
        break;
    }

    Product updateProduct = service.getProductById(updateId);

    if (updateProduct != null) {

        BigDecimal newPrice = readBigDecimal(
                scanner, "Enter new price: ");

        if (newPrice.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Price must be greater than zero!");
            break;
        }

        int newMinStock = readInt(
                scanner, "Enter new minimum stock: ");

        if (newMinStock < 0) {
            System.out.println("Minimum stock cannot be negative!");
            break;
        }

        updateProduct.setPrice(newPrice);
        updateProduct.setMinStock(newMinStock);

        if (service.updateProduct(updateProduct)) {
            System.out.println("Product updated successfully!");
        } else {
            System.out.println("Product update failed!");
        }

    } else {
        System.out.println("Product not found!");
    }

    break;


case 5:

    int deleteId = readInt(
            scanner, "Enter product ID to delete: ");

    if (deleteId <= 0) {
        System.out.println("Product ID must be greater than zero!");
        break;
    }

    if (service.deleteProduct(deleteId)) {
        System.out.println("Product deleted successfully!");
    } else {
        System.out.println("Product deletion failed or product not found!");
    }

    break;

case 6:

    int stockInId = readInt(
            scanner, "Enter product ID: ");

    if (stockInId <= 0) {
        System.out.println("Product ID must be greater than zero!");
        break;
    }

    int stockInQuantity = readInt(
            scanner, "Enter quantity to add: ");

    if (stockInQuantity <= 0) {
        System.out.println("Quantity must be greater than zero!");
        break;
    }

    service.stockIn(stockInId, stockInQuantity);

    break;


case 7:

    int stockOutId = readInt(
            scanner, "Enter product ID: ");

    if (stockOutId <= 0) {
        System.out.println("Product ID must be greater than zero!");
        break;
    }

    int stockOutQuantity = readInt(
            scanner, "Enter quantity to remove: ");

    if (stockOutQuantity <= 0) {
        System.out.println("Quantity must be greater than zero!");
        break;
    }

    service.stockOut(stockOutId, stockOutQuantity);

    break;


                case 8:

                    List<Product> lowStockProducts =
                            service.getLowStockProducts();

                    System.out.println("\n--- Low Stock Products ---");

                    if (lowStockProducts.isEmpty()) {
                        System.out.println("No low stock products found.");
                    } else {
                        for (Product p : lowStockProducts) {
                            System.out.println(
                                    p.getId() + " | " +
                                    p.getName() + " | Quantity: " +
                                    p.getQuantity());
                        }
                    }

                    break;

                case 9:

                    List<StockMovement> movements =
                            service.getStockMovementHistory();

                    System.out.println("\n--- Stock Movement History ---");

                    if (movements.isEmpty()) {
                        System.out.println("No stock movement records found!");
                    } else {
                        for (StockMovement m : movements) {
                            System.out.println(
                                    "ID: " + m.getId() +
                                    " | Product ID: " + m.getProductId() +
                                    " | Type: " + m.getMovementType() +
                                    " | Quantity: " + m.getQuantity() +
                                    " | Date: " + m.getMovementDate());
                        }
                    }

                    break;

                case 0:

                    System.out.println(
                            "Thank you for using Inventory Management System!");

                    break;

                default:

                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        scanner.close();
    }

    // Method to read integer safely
    private static int readInt(Scanner scanner, String message) {

        while (true) {
            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    // Method to read decimal value safely
    private static BigDecimal readBigDecimal(
            Scanner scanner, String message) {

        while (true) {
            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid price! Please enter a valid amount.");
            }
        }
    }

    // Method to read non-empty text
    private static String readText(Scanner scanner, String message) {

        while (true) {
            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty!");
        }
    }

}