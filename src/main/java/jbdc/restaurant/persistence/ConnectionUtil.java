package jbdc.restaurant.persistence;

import lombok.NoArgsConstructor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class ConnectionUtil {

    private static final String URL = "jdbc:mysql://localhost:3306/TESTE";
    private static final String USER = "TESTE";
    private static final String PASSWORD = "TESTE";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
