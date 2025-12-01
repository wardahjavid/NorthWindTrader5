package com.pluralsight;

import javax.sql.DataSource;
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println("Application needs two arguments to run: " +
                    "java com.pluralsight.Main <username> <password>");
            System.exit(1);
        }

        String username = args[0];
        String password = args[1];

        // initialize the pooled DataSource
        Database.initialize(username, password);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("What do you want to do?");
            System.out.println("1) Display all products");
            System.out.println("2) Display all customers");
            System.out.println("3) Display all categories");
            System.out.println("0) Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> displayAllProducts();
                case 2 -> displayAllCustomers();
                case 3 -> displayAllCategories();
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void displayAllCategories() {
        String query = "SELECT CategoryID, CategoryName FROM Categories ORDER BY CategoryID";

        try (Connection connection = Database.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            System.out.println("Categories:");
            while (resultSet.next()) {
                int categoryId = resultSet.getInt("CategoryID");
                String categoryName = resultSet.getString("CategoryName");
                System.out.println(categoryId + ": " + categoryName);
            }

            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter the category ID: ");
            int categoryId = scanner.nextInt();

            displayProductsInCategory(categoryId);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void displayProductsInCategory(int categoryId) {
        String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM Products WHERE CategoryID = ?";

        try (Connection connection = Database.getDataSource().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, categoryId);

            try (ResultSet productResultSet = preparedStatement.executeQuery()) {
                System.out.println("\nProducts in the selected category:");
                while (productResultSet.next()) {
                    System.out.println("Product ID: " + productResultSet.getInt("ProductID"));
                    System.out.println("Product Name: " + productResultSet.getString("ProductName"));
                    System.out.println("Unit Price: " + productResultSet.getDouble("UnitPrice"));
                    System.out.println("Units In Stock: " + productResultSet.getInt("UnitsInStock"));
                    System.out.println("-----------------------------------------");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void displayAllProducts() {
        String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM Products";

        try (Connection connection = Database.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet results = statement.executeQuery()) {

            while (results.next()) {
                System.out.println("Product ID: " + results.getInt("ProductID"));
                System.out.println("Product Name: " + results.getString("ProductName"));
                System.out.println("Unit Price: " + results.getDouble("UnitPrice"));
                System.out.println("Units In Stock: " + results.getInt("UnitsInStock"));
                System.out.println("-----------------------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void displayAllCustomers() {
        String query = "SELECT ContactName, CompanyName, City, Country, Phone FROM Customers ORDER BY Country";

        try (Connection connection = Database.getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet results = statement.executeQuery()) {

            while (results.next()) {
                System.out.println("Contact Name: " + results.getString("ContactName"));
                System.out.println("Company Name: " + results.getString("CompanyName"));
                System.out.println("City: " + results.getString("City"));
                System.out.println("Country: " + results.getString("Country"));
                System.out.println("Phone: " + results.getString("Phone"));
                System.out.println("-----------------------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
