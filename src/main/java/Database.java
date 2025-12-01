package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;

public class Database {

    private static BasicDataSource dataSource;

    // Initialize the DataSource once
    public static void initialize(String username, String password) {

        dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");

        // Optional for performance
        dataSource.setInitialSize(5);
        dataSource.setMaxTotal(10);
    }

    public static DataSource getDataSource() {
        return dataSource;
    }
}
