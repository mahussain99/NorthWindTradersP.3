package com.pluralsight;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        if (args.length != 2) {
            System.out.println("Applications need to proper username and password");
            System.exit(1);
        }
        String username = args[0];
        String password = args[1];

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("Home Screen");
            System.out.println("Chose an option");
            System.out.println("1) Display all products");
            System.out.println("2) Display all customers");
            System.out.println("0) Exit");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    Displayallproducts(username, password);
                    break;
                case "2":
                    Displayallcustomers(username, password);
                    break;
                case "0":
                    System.out.println("Exit");
                    return;
                default:
                    System.out.println("Invalid option");
                    break;

            }
        }
    }

    private static void Displayallproducts(String username, String password) {

        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/northwind",
                    username,
                    password
            );

            String query = """
                    SELECT ProductID, ProductName, UnitPrice, UnitsInStock
                    FROM products;
                    """;

            preparedStatement = connection.prepareStatement(query);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                int productID = resultSet.getInt("ProductID");
                String productName = resultSet.getString("ProductName");
                double unitPrice = resultSet.getDouble("UnitPrice");
                int unitInStock = resultSet.getInt("UnitsInStock");

                System.out.println("Product ID: " + productID);
                System.out.println("Product Name: " + productName);
                System.out.println("UnitPrice: " + unitPrice);
                System.out.println("Units in Stock: " + unitInStock);
                System.out.println("--------------------------------------");
            }

        } catch (Exception e) {
            System.out.println(" Show me run time error");
            e.printStackTrace();

        } finally {
            if (resultSet != null) {
                try {
                    resultSet.close();

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (preparedStatement != null) {
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static void Displayallcustomers(String username, String password) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet results = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/northwind",
                    username,
                    password
            );

            String query = """
                     "SELECT ContactName, CompanyName, City, Country, Phone
                     FROM Customers ORDER BY Country";
                    """;

            preparedStatement = connection.prepareStatement(query);
            results = preparedStatement.executeQuery();

            while (results.next()) {
                String contactName = results.getString("ContactName");
                String companyName = results.getString("CompanyName");
                String city = results.getString("City");
                String country = results.getString("Country");
                String phone = results.getString("Phone");

                System.out.println("Contact Name: " + contactName);
                System.out.println("Company Name: " + companyName);
                System.out.println("City: " + city);
                System.out.println("Country: " + country);
                System.out.println("Phone: " + phone);

            }

        } catch (Exception e) {
            System.out.println("Show me run time error");
            e.printStackTrace();

        } finally {
            if (results != null) {
                try {
                    results.close();

                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (preparedStatement != null) {
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}




