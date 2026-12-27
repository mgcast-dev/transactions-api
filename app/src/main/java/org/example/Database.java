package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Database {
    private static final String URL = "jdbc:postgresql://localhost:5432/bank"; // bank is the name of the db

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, "bank", "bank"); //connect using the url, the user and password
    }
}
